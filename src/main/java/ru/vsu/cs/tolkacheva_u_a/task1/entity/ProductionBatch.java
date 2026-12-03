package ru.vsu.cs.tolkacheva_u_a.task1.entity;

import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.time.LocalDateTime;
import java.util.UUID;

public class ProductionBatch extends AbstractEntity {
    private final UUID orderId;
    private final LocalDateTime completedAt;
    private final ProductionStatus status;

    public ProductionBatch(UUID orderId) {
        this(
                UUID.randomUUID(),
                orderId,
                LocalDateTime.now(),
                ProductionStatus.COMPLETED
        );
    }

    public ProductionBatch(UUID id, UUID orderId,
                           LocalDateTime completedAt,
                           ProductionStatus status) {
        super(id);

        if (orderId == null)
            throw new ValidationException("Не указан заказ.");

        if (completedAt == null)
            throw new ValidationException("Не указано время завершения производства.");

        if (status == null)
            throw new ValidationException("Не указан статус производства.");

        this.orderId = orderId;
        this.completedAt = completedAt;
        this.status = status;
    }

    public UUID getOrderId() { return orderId; }

    public LocalDateTime getCompletedAt() { return completedAt; }

    public ProductionStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "Партия " + getId()
                + " | заказ=" + orderId
                + " | статус=" + status
                + " | завершено=" + completedAt;
    }
}
