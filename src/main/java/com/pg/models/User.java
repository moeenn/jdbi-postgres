package com.pg.models;

import java.time.LocalDateTime;
import java.util.UUID;

import org.jdbi.v3.core.mapper.reflect.ColumnName;

public class User {
    public UUID id;
    public String email;
    public String name;
    public String password;

    @ColumnName("created_at")
    public LocalDateTime createdAt;

    @ColumnName("deleted_at")
    public LocalDateTime deletedAt;

    public User() {
    }

    public User(String email, String name, String password) {
        this.id = UUID.randomUUID();
        this.email = email;
        this.name = name;
        this.password = password; // TOOD: hash.
        this.createdAt = LocalDateTime.now();
        this.deletedAt = null;
    }
}
