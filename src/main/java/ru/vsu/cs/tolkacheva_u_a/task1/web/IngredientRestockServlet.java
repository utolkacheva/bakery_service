package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.EntityNotFoundException;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.UUID;

@WebServlet("/ingredients/restock")
public class IngredientRestockServlet extends BaseServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {
            UUID id = parseUuid(request.getParameter("id"));
            BigDecimal amount = parseDecimal(request.getParameter("amount"));

            core().restockIngredient(id, amount);

            redirect(request, response, "/ingredients");

        } catch (ValidationException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            showError(request, response, e.getMessage());

        } catch (EntityNotFoundException e) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);

            showError(request, response, e.getMessage());
        }
    }

    private void showError(HttpServletRequest request,
                           HttpServletResponse response,
                           String message)
            throws ServletException, IOException {

        request.setAttribute("error", message);
        request.setAttribute("ingredients", core().getIngredients());

        forward(request, response, "ingredients/list");
    }
}
