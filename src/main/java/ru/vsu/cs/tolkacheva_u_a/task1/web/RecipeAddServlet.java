package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Ingredient;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.EntityNotFoundException;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

@WebServlet("/recipes/new")
public class RecipeAddServlet extends BaseServlet {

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

            Map<UUID, BigDecimal> amounts = new LinkedHashMap<>();

            for (Ingredient ingredient : core().getIngredients()) {

                String value = request.getParameter(
                        "amount_" + ingredient.getId()
                );

                if (value != null && !value.isBlank()) {
                    amounts.put(ingredient.getId(), parseDecimal(value));
                }
            }

            core().addRecipe(productId, amounts);

            redirect(request, response, "/recipes");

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

        request.setAttribute("products", core().getProducts());
        request.setAttribute("ingredients", core().getIngredients());

        forward(request, response, "recipes/form");
    }
}
