package ru.vsu.cs.tolkacheva_u_a.task1.database;

import org.flywaydb.core.Flyway;

public final class DatabaseMigration {

    private DatabaseMigration() {
    }

    public static void migrate() {
        Flyway flyway = Flyway.configure()
                .dataSource(
                        DatabaseConnection.getUrl(),
                        DatabaseConnection.getUser(),
                        DatabaseConnection.getPassword()
                )
                .locations("classpath:db/migration")
                .load();

        flyway.migrate();
    }
}