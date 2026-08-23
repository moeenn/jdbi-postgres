package com.pg.lib.database;

public record DatabaseConfig(
        String uri,
        String user,
        String password,
        int poolSize) {

    public DatabaseConfig {
        if (!uri.startsWith("jdbc:postgresql:")) {
            throw new IllegalArgumentException("database uri must begin with 'jdbc:postgresql'");
        }
    }
}
