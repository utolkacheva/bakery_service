package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Order;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.OrderStatus;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Product;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.EntityNotFoundException;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@WebServlet("/orders")
public class OrderListServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        showOrders(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            UUID id = parseUuid(request.getParameter("id"));
            String action = request.getParameter("action");

            if ("produce".equals(action)) {
                core().produceOrder(id);

            } else if ("cancel".equals(action)) {
                core().cancelOrder(id);

            } else {
                throw new ValidationException("Неизвестное действие.");
            }

            redirect(request, response, "/orders");

        } catch (ValidationException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("error", e.getMessage());

            showOrders(request, response);

        } catch (EntityNotFoundException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            request.setAttribute("error", e.getMessage());

            showOrders(request, response);
        }
    }

    private void showOrders(HttpServletRequest request,
                            HttpServletResponse response)
            throws ServletException, IOException {

        Map<UUID, Product> productsById = new HashMap<>();

        for (Product product : core().getProducts()) {
            productsById.put(product.getId(), product);
        }

        List<Order> orders = core().getOrders();

        boolean pending = "NEW".equals(request.getParameter("status"));

        if (pending) {
            orders = orders.stream()
                    .filter(order -> order.getStatus() == OrderStatus.NEW)
                    .toList();
        }

        request.setAttribute("productsById", productsById);
        request.setAttribute("orders", orders);
        request.setAttribute("pending", pending);

        forward(request, response, "orders/list");
    }
}
