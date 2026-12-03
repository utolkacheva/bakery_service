package ru.vsu.cs.tolkacheva_u_a.task1.transaction;

import java.util.function.Supplier;

public interface TransactionManager {

    <T> T execute(Supplier<T> operation);
}
