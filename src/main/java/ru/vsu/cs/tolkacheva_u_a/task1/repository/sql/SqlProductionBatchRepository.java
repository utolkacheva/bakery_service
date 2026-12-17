package ru.vsu.cs.tolkacheva_u_a.task1.repository.sql;

import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseExecutor;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.ProductionBatch;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.ProductionStatus;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.UUID;

public class SqlProductionBatchRepository
        extends AbstractSqlRepository<ProductionBatch> {

    private static final String SAVE_SQL = """
            INSERT INTO production_batches
                (id, order_id, completed_at, status)
            VALUES (?, ?, ?, ?)
            ON CONFLICT (id) DO UPDATE SET
                order_id = EXCLUDED.order_id,
                completed_at = EXCLUDED.completed_at,
                status = EXCLUDED.status
            """;

    private static final String DELETE_SQL = """
            DELETE FROM production_batches
            WHERE id = ?
            """;

    private static final String FIND_BY_ID_SQL = """
            SELECT id, order_id, completed_at, status
            FROM production_batches
            WHERE id = ?
            """;

    private static final String FIND_ALL_SQL = """
            SELECT id, order_id, completed_at, status
            FROM production_batches
            """;

    private static final String EXISTS_BY_ID_SQL = """
            SELECT EXISTS (
                SELECT 1
                FROM production_batches
                WHERE id = ?
            )
            """;

    public SqlProductionBatchRepository() {
        super(
                DELETE_SQL,
                FIND_BY_ID_SQL,
                FIND_ALL_SQL,
                EXISTS_BY_ID_SQL
        );
    }

    @Override
    public void save(ProductionBatch batch) {
        if (batch == null) {
            throw new IllegalArgumentException(
                    "Нельзя сохранить null."
            );
        }

        DatabaseExecutor.execute(connection -> {
            try (PreparedStatement statement =
                         connection.prepareStatement(SAVE_SQL)) {

                statement.setObject(1, batch.getId());
                statement.setObject(2, batch.getOrderId());
                statement.setObject(3, batch.getCompletedAt());
                statement.setString(4, batch.getStatus().name());

                statement.executeUpdate();

                return null;
            }
        });
    }

    @Override
    protected ProductionBatch mapRow(ResultSet resultSet)
            throws SQLException {

        return new ProductionBatch(
                resultSet.getObject("id", UUID.class),
                resultSet.getObject("order_id", UUID.class),
                resultSet.getObject(
                        "completed_at", LocalDateTime.class
                ),
                ProductionStatus.valueOf(
                        resultSet.getString("status")
                )
        );
    }
}
