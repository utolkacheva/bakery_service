package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Order;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Product;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@WebServlet("/batches")
public class BatchListServlet extends BaseServlet {

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        Map<UUID, Product> productsById = new HashMap<>();

        for (Product product : core().getProducts()) {
            productsById.put(product.getId(), product);
        }

        Map<UUID, Order> ordersById = new HashMap<>();

        for (Order order : core().getOrders()) {
            ordersById.put(order.getId(), order);
        }

        request.setAttribute("productsById", productsById);
        request.setAttribute("ordersById", ordersById);
        request.setAttribute("batches", core().getBatches());
        request.setAttribute("dateFormat", DATE_FORMAT);

        forward(request, response, "batches/list");
    }
}
