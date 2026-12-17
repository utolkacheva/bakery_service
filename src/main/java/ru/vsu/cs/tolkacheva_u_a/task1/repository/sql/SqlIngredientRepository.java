package ru.vsu.cs.tolkacheva_u_a.task1.repository.sql;

import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseExecutor;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Ingredient;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class SqlIngredientRepository
        extends AbstractSqlRepository<Ingredient> {

    private static final String SAVE_SQL = """
            INSERT INTO ingredients (id, name, unit, quantity)
            VALUES (?, ?, ?, ?)
            ON CONFLICT (id) DO UPDATE SET
                name = EXCLUDED.name,
                unit = EXCLUDED.unit,
                quantity = EXCLUDED.quantity
            """;

    private static final String DELETE_SQL = """
            DELETE FROM ingredients
            WHERE id = ?
            """;

    private static final String FIND_BY_ID_SQL = """
            SELECT id, name, unit, quantity
            FROM ingredients
            WHERE id = ?
            """;

    private static final String FIND_ALL_SQL = """
            SELECT id, name, unit, quantity
            FROM ingredients
            """;

    private static final String EXISTS_BY_ID_SQL = """
            SELECT EXISTS (
                SELECT 1
                FROM ingredients
                WHERE id = ?
            )
            """;

    public SqlIngredientRepository() {
        super(
                DELETE_SQL,
                FIND_BY_ID_SQL,
                FIND_ALL_SQL,
                EXISTS_BY_ID_SQL
        );
    }

    @Override
    public void save(Ingredient ingredient) {
        if (ingredient == null) {
            throw new IllegalArgumentException(
                    "Нельзя сохранить null."
            );
        }

        DatabaseExecutor.execute(connection -> {
            try (PreparedStatement statement =
                         connection.prepareStatement(SAVE_SQL)) {

                statement.setObject(1, ingredient.getId());
                statement.setString(2, ingredient.getName());
                statement.setString(3, ingredient.getUnit());
                statement.setBigDecimal(4, ingredient.getQuantity());

                statement.executeUpdate();

                return null;
            }
        });
    }

    @Override
    protected Ingredient mapRow(ResultSet resultSet)
            throws SQLException {

        return new Ingredient(
                resultSet.getObject("id", UUID.class),
                resultSet.getString("name"),
                resultSet.getString("unit"),
                resultSet.getBigDecimal("quantity")
        );
    }
}
