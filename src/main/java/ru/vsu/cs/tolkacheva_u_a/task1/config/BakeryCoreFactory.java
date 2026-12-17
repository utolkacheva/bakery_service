package ru.vsu.cs.tolkacheva_u_a.task1.config;

import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseMigration;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlProductRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlIngredientRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlRecipeRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlOrderRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.repository.sql.SqlProductionBatchRepository;
import ru.vsu.cs.tolkacheva_u_a.task1.transaction.SqlTransactionManager;

public final class BakeryCoreFactory {

    private BakeryCoreFactory() {
    }

    public static BakeryCore create() {
        DatabaseMigration.migrate();

        return new BakeryCore(
                new SqlProductRepository(),
                new SqlIngredientRepository(),
                new SqlRecipeRepository(),
                new SqlOrderRepository(),
                new SqlProductionBatchRepository(),
                new SqlTransactionManager()
        );
    }
}
