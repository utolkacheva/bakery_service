package ru.vsu.cs.tolkacheva_u_a.task1.ui;

import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Ingredient;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Product;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Recipe;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class RecipeCommands {
    private final BakeryCore core;
    private final ConsoleInput input;
    private final ProductCommands productCommands;
    private final IngredientCommands ingredientCommands;

    public RecipeCommands(BakeryCore core,
                          ConsoleInput input,
                          ProductCommands productCommands,
                          IngredientCommands ingredientCommands) {
        this.core = core;
        this.input = input;
        this.productCommands = productCommands;
        this.ingredientCommands = ingredientCommands;
    }

    public void addRecipe() {
        productCommands.listProducts();

        UUID productId = input.readUuid("ID изделия для рецепта: ");

        ingredientCommands.listIngredients();

        int count = input.readInt("Количество видов ингредиентов в рецепте: ");

        if (count <= 0) {
            throw new IllegalArgumentException(
                    "Количество ингредиентов должно быть положительным."
            );
        }

        Map<UUID, BigDecimal> amounts = new LinkedHashMap<>();

        for (int i = 0; i < count; i++) {
            UUID ingredientId = input.readUuid(
                    "ID ингредиента #" + (i + 1) + ": "
            );

            BigDecimal amount = input.readDecimal(
                    "Расход на одну единицу изделия: "
            );

            if (amounts.putIfAbsent(ingredientId, amount) != null) {
                throw new IllegalArgumentException(
                        "Один ингредиент нельзя добавлять в рецепт дважды."
                );
            }
        }

        Recipe recipe = core.addRecipe(productId, amounts);

        System.out.println("Рецепт создан ID: " + recipe.getId());
    }

    public void listRecipes() {
        List<Recipe> recipes = core.getRecipes();

        if (recipes.isEmpty()) {
            System.out.println("Рецептов пока нет.");
            return;
        }

        for (Recipe recipe : recipes) {
            Product product = core.getProduct(recipe.getProductId());

            System.out.println(
                    "Рецепт " + recipe.getId()
                            + " изделие: " + product.getName()
            );

            recipe.getIngredientAmounts().forEach((id, amount) -> {
                Ingredient ingredient = core.getIngredient(id);

                System.out.println(
                        "  - " + ingredient.getName()
                                + ": " + amount
                                + " " + ingredient.getUnit()
                );
            });
        }
    }
}