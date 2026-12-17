package ru.vsu.cs.tolkacheva_u_a.task1.transaction;

import ru.vsu.cs.tolkacheva_u_a.task1.database.DatabaseExecutor;

import java.util.function.Supplier;

public class SqlTransactionManager implements TransactionManager {

    @Override
    public <T> T execute(Supplier<T> operation) {
        return DatabaseExecutor.inTransaction(
                connection -> operation.get()
        );
    }
}
