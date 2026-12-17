package ru.vsu.cs.tolkacheva_u_a.task1.repository.sql;

import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseExecutor;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Recipe;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

public class SqlRecipeRepository
        extends AbstractSqlRepository<Recipe> {

    private static final String SAVE_SQL = """
            INSERT INTO recipes (id, product_id)
            VALUES (?, ?)
            ON CONFLICT (id) DO UPDATE SET
                product_id = EXCLUDED.product_id
            """;

    private static final String DELETE_SQL = """
            DELETE FROM recipes
            WHERE id = ?
            """;

    private static final String FIND_BY_ID_SQL = """
            SELECT id, product_id
            FROM recipes
            WHERE id = ?
            """;

    private static final String FIND_ALL_SQL = """
            SELECT id, product_id
            FROM recipes
            """;

    private static final String EXISTS_BY_ID_SQL = """
            SELECT EXISTS (
                SELECT 1
                FROM recipes
                WHERE id = ?
            )
            """;

    private static final String DELETE_INGREDIENTS_SQL = """
            DELETE FROM recipe_ingredients
            WHERE recipe_id = ?
            """;

    private static final String INSERT_INGREDIENT_SQL = """
            INSERT INTO recipe_ingredients
                (recipe_id, ingredient_id, amount)
            VALUES (?, ?, ?)
            """;

    private static final String FIND_INGREDIENTS_SQL = """
            SELECT ingredient_id, amount
            FROM recipe_ingredients
            WHERE recipe_id = ?
            """;

    public SqlRecipeRepository() {
        super(
                DELETE_SQL,
                FIND_BY_ID_SQL,
                FIND_ALL_SQL,
                EXISTS_BY_ID_SQL
        );
    }

    @Override
    public void save(Recipe recipe) {
        if (recipe == null) {
            throw new IllegalArgumentException(
                    "Нельзя сохранить null."
            );
        }

        DatabaseExecutor.inTransaction(connection -> {

            try (PreparedStatement statement =
                         connection.prepareStatement(SAVE_SQL)) {

                statement.setObject(1, recipe.getId());
                statement.setObject(2, recipe.getProductId());

                statement.executeUpdate();
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(
                                 DELETE_INGREDIENTS_SQL)) {

                statement.setObject(1, recipe.getId());
                statement.executeUpdate();
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(
                                 INSERT_INGREDIENT_SQL)) {

                for (Map.Entry<UUID, BigDecimal> entry :
                        recipe.getIngredientAmounts().entrySet()) {

                    statement.setObject(1, recipe.getId());
                    statement.setObject(2, entry.getKey());
                    statement.setBigDecimal(3, entry.getValue());

                    statement.addBatch();
                }

                statement.executeBatch();
            }

            return null;
        });
    }

    @Override
    protected Recipe mapRow(ResultSet resultSet)
            throws SQLException {

        UUID id = resultSet.getObject("id", UUID.class);
        UUID productId =
                resultSet.getObject("product_id", UUID.class);

        Map<UUID, BigDecimal> ingredientAmounts =
                new LinkedHashMap<>();

        try (PreparedStatement statement =
                     resultSet.getStatement()
                             .getConnection()
                             .prepareStatement(FIND_INGREDIENTS_SQL)) {

            statement.setObject(1, id);

            try (ResultSet ingredientsResult =
                         statement.executeQuery()) {

                while (ingredientsResult.next()) {

                    UUID ingredientId =
                            ingredientsResult.getObject(
                                    "ingredient_id", UUID.class);

                    BigDecimal amount =
                            ingredientsResult.getBigDecimal(
                                    "amount");

                    ingredientAmounts.put(
                            ingredientId, amount
                    );
                }
            }
        }

        return new Recipe(
                id,
                productId,
                ingredientAmounts
        );
    }
}
