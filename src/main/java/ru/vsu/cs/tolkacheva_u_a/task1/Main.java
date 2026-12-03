package ru.vsu.cs.tolkacheva_u_a.task1;

import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseMigration;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.impl.InMemoryIngredientRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.impl.InMemoryOrderRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.impl.InMemoryProductRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.impl.InMemoryProductionBatchRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.impl.InMemoryRecipeRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        DatabaseMigration.migrate();

        BakeryCore core = new BakeryCore(
                new InMemoryProductRepository(),
                new InMemoryIngredientRepository(),
                new InMemoryRecipeRepository(),
                new InMemoryOrderRepository(),
                new InMemoryProductionBatchRepository()
        );

        new ConsoleUI(core).start();
    }
}