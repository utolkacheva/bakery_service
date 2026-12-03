package ru.vsu.cs.tolkacheva_u_a.task1.ui;

import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.AppException;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class ConsoleUI {
    private final ConsoleInput input;
    private final Map<String, Runnable> commands = new LinkedHashMap<>();

    public ConsoleUI(BakeryCore core) {
        input = new ConsoleInput();

        ProductCommands productCommands =
                new ProductCommands(core, input);

        IngredientCommands ingredientCommands =
                new IngredientCommands(core, input);

        RecipeCommands recipeCommands =
                new RecipeCommands(
                        core,
                        input,
                        productCommands,
                        ingredientCommands
                );

        OrderCommands orderCommands =
                new OrderCommands(core, input, productCommands);

        commands.put("product add", productCommands::addProduct);
        commands.put("product list", productCommands::listProducts);
        commands.put("product delete", productCommands::deleteProduct);

        commands.put("ingredient add", ingredientCommands::addIngredient);
        commands.put("ingredient list", ingredientCommands::listIngredients);
        commands.put("ingredient restock", ingredientCommands::restockIngredient);

        commands.put("recipe add", recipeCommands::addRecipe);
        commands.put("recipe list", recipeCommands::listRecipes);

        commands.put("order add", orderCommands::createOrder);
        commands.put("order list", orderCommands::listOrders);
        commands.put("order produce", orderCommands::produceOrder);
        commands.put("order cancel", orderCommands::cancelOrder);

        commands.put("batch list", orderCommands::listBatches);

        commands.put("help", this::printMenu);
    }

    public void start() {
        System.out.println("BAKERY SERVICE");

        printMenu();

        while (true) {
            String choice = input.readText("\nВведите команду: ")
                    .trim()
                    .toLowerCase(Locale.ROOT)
                    .replaceAll("\\s+", " ");

            if ("exit".equals(choice)) {
                break;
            }

            Runnable command = commands.get(choice);

            if (command == null) {
                System.out.println(
                        "Неизвестная команда. Введите help для просмотра команд."
                );
                continue;
            }

            try {
                command.run();
            } catch (AppException | IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println(
                        "Не удалось выполнить операцию. Проверьте введённые данные."
                );
            }
        }

        System.out.println(
                "Работа приложения завершена. Данные хранились только в памяти."
        );
    }

    private void printMenu() {
        System.out.println("""

                МЕНЮ

                product add         Добавить изделие
                product list        Показать каталог
                product delete      Удалить изделие по ID

                ingredient add      Добавить ингредиент
                ingredient list     Показать склад
                ingredient restock  Пополнить ингредиент

                recipe add          Создать рецепт
                recipe list         Показать рецепты

                order add           Создать заказ
                order list          Показать заказы
                order produce       Запустить производство заказа
                order cancel        Отменить заказ

                batch list          Показать производственные партии

                help                Показать меню
                exit                Выход
                """);
    }
}