package ru.vsu.cs.tolkacheva_u_a.task1.entity;

import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.math.BigDecimal;
import java.util.UUID;

public class Order extends AbstractEntity {
    private final UUID productId;
    private final int quantity;
    private final BigDecimal totalPrice;
    private OrderStatus status;

    public Order(UUID productId, int quantity, BigDecimal unitPrice) {
        this(
                UUID.randomUUID(),
                productId,
                quantity,
                calculateTotalPrice(quantity, unitPrice),
                OrderStatus.NEW
        );
    }

    public Order(UUID id, UUID productId, int quantity,
                 BigDecimal totalPrice, OrderStatus status) {
        super(id);

        if (productId == null)
            throw new ValidationException("Не выбрано изделие.");

        if (quantity <= 0)
            throw new ValidationException("Количество в заказе должно быть больше нуля.");

        if (totalPrice == null || totalPrice.signum() <= 0)
            throw new ValidationException("Стоимость заказа должна быть больше нуля.");

        if (status == null)
            throw new ValidationException("Статус заказа не может быть пустым.");

        this.productId = productId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    private static BigDecimal calculateTotalPrice(int quantity,
                                                  BigDecimal unitPrice) {
        if (quantity <= 0)
            throw new ValidationException("Количество в заказе должно быть больше нуля.");

        if (unitPrice == null || unitPrice.signum() <= 0)
            throw new ValidationException("Цена изделия должна быть больше нуля.");

        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public UUID getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public OrderStatus getStatus() { return status; }

    public void markReady() {
        if (status != OrderStatus.NEW)
            throw new ValidationException("Производить можно только новый заказ.");

        status = OrderStatus.READY;
    }

    public void cancel() {
        if (status != OrderStatus.NEW)
            throw new ValidationException("Отменить можно только новый заказ.");

        status = OrderStatus.CANCELLED;
    }

    @Override
    public String toString() {
        return String.format(
                "Заказ %s | изделие=%s | количество=%d | сумма=%s руб. | статус=%s",
                getId(), productId, quantity, totalPrice.toPlainString(), status
        );
    }
}
