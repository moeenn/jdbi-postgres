package com.pg.repos;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.jdbi.v3.core.mapper.reflect.ColumnName;
import org.jdbi.v3.core.mapper.reflect.FieldMapper;
import com.pg.lib.database.Database;
import com.pg.models.User;
import com.pg.models.UserRecord;

public class UserRepo {
    private final Database db;

    public UserRepo(Database db) {
        this.db = db;
    }

    public void createUser(User user) {
        final String query = """
                insert into users (id, email, name, password, created_at, deleted_at)
                values (?, ?, ?, ?, ?, ?)
                """;

        try (var handle = db.open()) {
            handle.execute(
                    query,
                    user.id,
                    user.email,
                    user.name,
                    user.password,
                    user.createdAt,
                    user.deletedAt);
        }
    }

    public final record PaginatedUsers(
            int total,
            List<UserRecord> data) {
    }

    static class ListUsersQueryRow {
        public int total;
        public UUID id;
        public String email;
        public String name;
        @ColumnName("created_at")
        public String createdAt;

        public ListUsersQueryRow() {
        }
    }

    public PaginatedUsers listUsers(int limit, int offset) {
        final String query = """
                select
                    u.id,
                    u.email,
                    u.name,
                    u.created_at,
                    count(*) over() as total
                from users u
                where deleted_at is null
                limit :limit
                offset :offset
                    """;

        try (var handle = db.open()) {
            var rows = handle.createQuery(query)
                    .bind("limit", limit)
                    .bind("offset", offset)
                    .map(FieldMapper.of(ListUsersQueryRow.class)).list();

            if (rows.size() == 0) {
                return new PaginatedUsers(0, new ArrayList<>());
            }

            var total = rows.get(0).total;
            var data = rows.stream().map(r -> new UserRecord(r.id, r.email, r.name, r.createdAt)).toList();
            return new PaginatedUsers(total, data);
        }
    }
}
