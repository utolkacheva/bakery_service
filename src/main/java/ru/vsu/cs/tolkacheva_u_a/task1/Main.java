package ru.vsu.cs.tolkacheva_u_a.task1;

import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseMigration;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlIngredientRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlOrderRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlProductRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlProductionBatchRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlRecipeRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.transaction.SqlTransactionManager;
import ru.vsu.cs.tolkacheva_u_a.task1.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {
        DatabaseMigration.migrate();

        BakeryCore core = new BakeryCore(
                new SqlProductRepository(),
                new SqlIngredientRepository(),
                new SqlRecipeRepository(),
                new SqlOrderRepository(),
                new SqlProductionBatchRepository(),
                new SqlTransactionManager()
        );

        new ConsoleUI(core).start();
    }
}
