package ru.vsu.cs.tolkacheva_u_a.task1.database;

import ru.vsu.cs.tolkacheva_u_a.task1.ex.DatabaseException;

import java.sql.Connection;
import java.sql.SQLException;

public final class DatabaseExecutor {

    private static final ThreadLocal<Connection> CURRENT_CONNECTION =
            new ThreadLocal<>();

    private DatabaseExecutor() {
    }

    @FunctionalInterface
    public interface SqlOperation<T> {
        T execute(Connection connection) throws SQLException;
    }

    public static <T> T execute(SqlOperation<T> operation) {
        Connection currentConnection = CURRENT_CONNECTION.get();

        if (currentConnection != null) {
            try {
                return operation.execute(currentConnection);
            } catch (SQLException e) {
                throw new DatabaseException(
                        "Ошибка выполнения SQL-запроса.", e
                );
            }
        }

        try (Connection connection = DatabaseConnection.getConnection()) {
            return operation.execute(connection);
        } catch (SQLException e) {
            throw new DatabaseException(
                    "Ошибка работы с базой данных.", e
            );
        }
    }

    public static <T> T inTransaction(SqlOperation<T> operation) {
        if (CURRENT_CONNECTION.get() != null) {
            return execute(operation);
        }

        try (Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            CURRENT_CONNECTION.set(connection);

            try {
                T result = operation.execute(connection);
                connection.commit();
                return result;

            } catch (SQLException | RuntimeException | Error e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }

                throw e;

            } finally {
                CURRENT_CONNECTION.remove();
            }

        } catch (SQLException e) {
            throw new DatabaseException(
                    "Ошибка выполнения транзакции.", e
            );
        }
    }
}