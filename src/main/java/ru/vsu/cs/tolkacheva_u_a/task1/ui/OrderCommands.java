package ru.vsu.cs.tolkacheva_u_a.task1.ui;

import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Order;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.ProductionBatch;

import java.util.List;
import java.util.UUID;

public class OrderCommands {
    private final BakeryCore core;
    private final ConsoleInput input;
    private final ProductCommands productCommands;

    public OrderCommands(BakeryCore core,
                         ConsoleInput input,
                         ProductCommands productCommands) {
        this.core = core;
        this.input = input;
        this.productCommands = productCommands;
    }

    public void createOrder() {
        productCommands.listProducts();

        UUID productId = input.readUuid("ID изделия: ");
        int quantity = input.readInt("Количество изделий: ");

        System.out.println(
                "Заказ создан: " + core.createOrder(productId, quantity)
        );
    }

    public void listOrders() {
        List<Order> orders = core.getOrders();

        if (orders.isEmpty()) {
            System.out.println("Заказов пока нет.");
            return;
        }

        orders.forEach(System.out::println);
    }

    public void produceOrder() {
        listOrders();

        UUID orderId = input.readUuid("ID заказа для производства: ");

        System.out.println(
                "Производство завершено: " + core.produceOrder(orderId)
        );
    }

    public void cancelOrder() {
        core.cancelOrder(input.readUuid("ID заказа: "));

        System.out.println("Заказ отменён.");
    }

    public void listBatches() {
        List<ProductionBatch> batches = core.getBatches();

        if (batches.isEmpty()) {
            System.out.println("Производственных партий пока нет.");
            return;
        }

        batches.forEach(System.out::println);
    }
}