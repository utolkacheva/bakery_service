package ru.vsu.cs.tolkacheva_u_a.task1.ui;

import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Product;

import java.math.BigDecimal;
import java.util.List;

public class ProductCommands {
    private final BakeryCore core;
    private final ConsoleInput input;

    public ProductCommands(BakeryCore core, ConsoleInput input) {
        this.core = core;
        this.input = input;
    }

    public void addProduct() {
        String name = input.readText("Название изделия: ");
        String category = input.readText("Категория: ");
        BigDecimal price = input.readDecimal("Цена: ");

        Product product = core.addProduct(name, category, price);

        System.out.println("Изделие добавлено: " + product);
    }

    public void listProducts() {
        List<Product> products = core.getProducts();

        if (products.isEmpty()) {
            System.out.println("Каталог пуст.");
            return;
        }

        products.forEach(System.out::println);
    }

    public void deleteProduct() {
        core.deleteProduct(input.readUuid("ID изделия: "));
        System.out.println("Изделие удалено.");
    }
}