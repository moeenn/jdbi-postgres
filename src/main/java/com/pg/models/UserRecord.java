package com.pg.models;

import java.util.UUID;
import org.jdbi.v3.core.mapper.reflect.ColumnName;

public class UserRecord {
    public UUID id;
    public String email;
    public String name;

    @ColumnName("created_at")
    public String createdAt;

    public UserRecord() {
    }

    public UserRecord(UUID id, String email, String name, String createdAt) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "UserRecord [id=" + id + ", email=" + email + ", name=" + name + ", createdAt=" + createdAt + "]";
    }
}
