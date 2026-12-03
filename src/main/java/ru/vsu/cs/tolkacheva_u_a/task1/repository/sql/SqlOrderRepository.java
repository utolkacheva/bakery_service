package ru.vsu.cs.tolkacheva_u_a.task1.repository.sql;

import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseExecutor;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Order;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.OrderStatus;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class SqlOrderRepository
        extends AbstractSqlRepository<Order> {

    private static final String SAVE_SQL = """
            INSERT INTO orders
                (id, product_id, quantity, total_price, status)
            VALUES (?, ?, ?, ?, ?)
            ON CONFLICT (id) DO UPDATE SET
                product_id = EXCLUDED.product_id,
                quantity = EXCLUDED.quantity,
                total_price = EXCLUDED.total_price,
                status = EXCLUDED.status
            """;

    private static final String DELETE_SQL = """
            DELETE FROM orders
            WHERE id = ?
            """;

    private static final String FIND_BY_ID_SQL = """
            SELECT id, product_id, quantity, total_price, status
            FROM orders
            WHERE id = ?
            """;

    private static final String FIND_ALL_SQL = """
            SELECT id, product_id, quantity, total_price, status
            FROM orders
            """;

    private static final String EXISTS_BY_ID_SQL = """
            SELECT EXISTS (
                SELECT 1
                FROM orders
                WHERE id = ?
            )
            """;

    public SqlOrderRepository() {
        super(
                DELETE_SQL,
                FIND_BY_ID_SQL,
                FIND_ALL_SQL,
                EXISTS_BY_ID_SQL
        );
    }

    @Override
    public void save(Order order) {
        if (order == null) {
            throw new IllegalArgumentException(
                    "Нельзя сохранить null."
            );
        }

        DatabaseExecutor.execute(connection -> {
            try (PreparedStatement statement =
                         connection.prepareStatement(SAVE_SQL)) {

                statement.setObject(1, order.getId());
                statement.setObject(2, order.getProductId());
                statement.setInt(3, order.getQuantity());
                statement.setBigDecimal(4, order.getTotalPrice());
                statement.setString(5, order.getStatus().name());

                statement.executeUpdate();

                return null;
            }
        });
    }

    @Override
    protected Order mapRow(ResultSet resultSet)
            throws SQLException {

        return new Order(
                resultSet.getObject("id", UUID.class),
                resultSet.getObject("product_id", UUID.class),
                resultSet.getInt("quantity"),
                resultSet.getBigDecimal("total_price"),
                OrderStatus.valueOf(
                        resultSet.getString("status")
                )
        );
    }
}
