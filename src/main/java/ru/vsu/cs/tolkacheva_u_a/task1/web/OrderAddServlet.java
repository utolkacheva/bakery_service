package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Recipe;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.EntityNotFoundException;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@WebServlet("/orders/new")
public class OrderAddServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        showForm(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            UUID productId = parseUuid(request.getParameter("productId"));
            int quantity = parseInt(request.getParameter("quantity"));

            core().createOrder(productId, quantity);

            redirect(request, response, "/orders");

        } catch (ValidationException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            request.setAttribute("error", e.getMessage());

            showForm(request, response);

        } catch (EntityNotFoundException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            request.setAttribute("error", e.getMessage());

            showForm(request, response);
        }
    }

    private void showForm(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        Set<UUID> productIds = core().getRecipes().stream()
                .map(Recipe::getProductId)
                .collect(Collectors.toSet());

        request.setAttribute("products", core().getProducts().stream()
                .filter(product -> productIds.contains(product.getId()))
                .toList());

        forward(request, response, "orders/form");
    }
}
