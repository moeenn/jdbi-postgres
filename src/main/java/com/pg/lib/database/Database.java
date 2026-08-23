package com.pg.lib.database;

import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.Jdbi;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.jdbi.v3.postgres.PostgresPlugin;

public class Database {
    private final Jdbi pool;

    public Database(DatabaseConfig config) {
        var poolConfig = new HikariConfig();
        poolConfig.setJdbcUrl(config.uri());
        poolConfig.setUsername(config.user());
        poolConfig.setPassword(config.password());
        poolConfig.setMaximumPoolSize(config.poolSize());

        var datasource = new HikariDataSource(poolConfig);
        pool = Jdbi.create(datasource)
                .installPlugin(new PostgresPlugin());
    }

    public Handle open() {
        return pool.open();
    }
}
