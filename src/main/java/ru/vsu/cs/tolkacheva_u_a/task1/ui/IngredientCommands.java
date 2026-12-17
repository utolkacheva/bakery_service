package ru.vsu.cs.tolkacheva_u_a.task1.ui;

import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Ingredient;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class IngredientCommands {
    private final BakeryCore core;
    private final ConsoleInput input;

    public IngredientCommands(BakeryCore core, ConsoleInput input) {
        this.core = core;
        this.input = input;
    }

    public void addIngredient() {
        String name = input.readText("Название ингредиента: ");
        String unit = input.readText("Единица измерения (кг, л, шт.): ");
        BigDecimal quantity = input.readDecimal("Начальный остаток: ");

        Ingredient ingredient = core.addIngredient(name, unit, quantity);

        System.out.println("Ингредиент добавлен: " + ingredient);
    }

    public void listIngredients() {
        List<Ingredient> ingredients = core.getIngredients();

        if (ingredients.isEmpty()) {
            System.out.println("Склад пуст.");
            return;
        }

        ingredients.forEach(System.out::println);
    }

    public void restockIngredient() {
        UUID id = input.readUuid("ID ингредиента: ");
        BigDecimal amount = input.readDecimal("Количество для пополнения: ");

        core.restockIngredient(id, amount);

        System.out.println("Остаток обновлён.");
    }
}