package com.pg;

import com.pg.lib.database.Database;
import com.pg.lib.database.DatabaseConfig;
import com.pg.repos.UserRepo;

public class Main {
    private static void run() throws Exception {
        final var dbConfig = new DatabaseConfig(
                "jdbc:postgresql://localhost:5432/dev",
                "devuser",
                "devpass",
                1);

        var db = new Database(dbConfig);
        var userRepo = new UserRepo(db);
        var users = userRepo.listUsers(10, 0);

        System.out.printf("total = %d\n", users.total());
        for (var u : users.data()) {
            System.out.println(u);
        }

        System.out.println("-- all done");
    }

    public static void main(String[] args) {
        try {
            Main.run();
        } catch (Exception e) {
            System.err.printf("error: %s.\n", e.getMessage());
        }
    }
}