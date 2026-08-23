package com.pg.repos;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.jdbi.v3.core.mapper.reflect.FieldMapper;
import com.pg.lib.database.Database;
import com.pg.models.User;
import com.pg.models.UserPaginated;

public class UserRepo {
    private final Database db;

    public UserRepo(Database db) {
        this.db = db;
    }

    public void create(User user) {
        // note that column names and arg names have different casing.
        final String query = """
                insert into users (id, email, name, role, password, created_at, deleted_at)
                values (:id, :email, :name, :role, :password, :createdAt, :deletedAt)
                """;

        try (var handle = db.get().open()) {
            handle.createUpdate(query).bindFields(user).execute();
        }
    }

    public void updatePassword(UUID id, String password) {
        final String query = """
                update users
                set password = :password
                where id = :id
                and deleted_at is null
                """;

        try (var handle = db.get().open()) {
            handle.createUpdate(query)
                    .bind("password", password)
                    .bind("id", id)
                    .execute();
        }
    }

    public final record PaginatedUsers(
            int total,
            List<User> data) {
    }

    public PaginatedUsers listUsers(int limit, int offset) {
        final String query = """
                select
                    u.*,
                    count(*) over() as total
                from users u
                where deleted_at is null
                limit :limit
                offset :offset
                    """;

        try (var handle = db.get().open()) {
            var rows = handle.createQuery(query)
                    .bind("limit", limit)
                    .bind("offset", offset)
                    .map(FieldMapper.of(UserPaginated.class)).list();

            if (rows.size() == 0) {
                return new PaginatedUsers(0, new ArrayList<>());
            }

            var total = rows.get(0).total;
            var data = rows.stream().map(r -> (User) r).toList();
            return new PaginatedUsers(total, data);
        }
    }

    public Optional<User> findByEmail(String email) {
        try (var handle = db.get().open()) {
            final String query = """
                    select * from users
                    where email = :email
                    and deleted_at is null
                    """;

            return handle.createQuery(query)
                    .bind("email", email)
                    .map(FieldMapper.of(User.class))
                    .findFirst();
        }
    }

    public void deleteUser(UUID id) {
        try (var handle = db.get().open()) {
            final String query = """
                    update users
                    set deleted_at = now()
                    where id = :id
                    """;

            handle.createUpdate(query)
                    .bind("id", id)
                    .execute();
        }
    }
}
