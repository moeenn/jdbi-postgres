package com.pg.models;

import java.time.LocalDateTime;
import java.util.UUID;
import org.jdbi.v3.core.mapper.reflect.ColumnName;

public class User {
    public UUID id;
    public String email;
    public String name;
    public String password;
    public UserRole role;

    @ColumnName("created_at")
    public LocalDateTime createdAt;

    @ColumnName("deleted_at")
    public LocalDateTime deletedAt;

    public User() {
    }

    public User(String email, String name, UserRole role, String password) {
        this.id = UUID.randomUUID();
        this.email = email;
        this.name = name;
        this.role = role;
        this.password = password; // TOOD: hash.
        this.createdAt = LocalDateTime.now();
        this.deletedAt = null;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", email=" + email + ", name=" + name + ", role=" + role + ", createdAt=" + createdAt
                + ", deletedAt=" + deletedAt + "]";
    }
}
