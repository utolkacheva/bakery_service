package ru.vsu.cs.tolkacheva_u_a.task1.repository.sql;

import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseExecutor;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class SqlProductRepository
        extends AbstractSqlRepository<Product> {

    private static final String SAVE_SQL = """
            INSERT INTO products (id, name, category, price)
            VALUES (?, ?, ?, ?)
            ON CONFLICT (id) DO UPDATE SET
                name = EXCLUDED.name,
                category = EXCLUDED.category,
                price = EXCLUDED.price
            """;

    private static final String DELETE_SQL = """
            DELETE FROM products
            WHERE id = ?
            """;

    private static final String FIND_BY_ID_SQL = """
            SELECT id, name, category, price
            FROM products
            WHERE id = ?
            """;

    private static final String FIND_ALL_SQL = """
            SELECT id, name, category, price
            FROM products
            """;

    private static final String EXISTS_BY_ID_SQL = """
            SELECT EXISTS (
                SELECT 1
                FROM products
                WHERE id = ?
            )
            """;

    public SqlProductRepository() {
        super(
                DELETE_SQL,
                FIND_BY_ID_SQL,
                FIND_ALL_SQL,
                EXISTS_BY_ID_SQL
        );
    }

    @Override
    public void save(Product product) {
        if (product == null) {
            throw new IllegalArgumentException(
                    "Нельзя сохранить null."
            );
        }

        DatabaseExecutor.execute(connection -> {
            try (PreparedStatement statement =
                         connection.prepareStatement(SAVE_SQL)) {

                statement.setObject(1, product.getId());
                statement.setString(2, product.getName());
                statement.setString(3, product.getCategory());
                statement.setBigDecimal(4, product.getPrice());

                statement.executeUpdate();

                return null;
            }
        });
    }

    @Override
    protected Product mapRow(ResultSet resultSet)
            throws SQLException {

        return new Product(
                resultSet.getObject("id", UUID.class),
                resultSet.getString("name"),
                resultSet.getString("category"),
                resultSet.getBigDecimal("price")
        );
    }
}
