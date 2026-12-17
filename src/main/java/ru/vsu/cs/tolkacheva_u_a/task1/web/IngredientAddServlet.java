package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.io.IOException;

@WebServlet("/ingredients/new")
public class IngredientAddServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        forward(request, response, "ingredients/form");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String unit = request.getParameter("unit");
        String quantity = request.getParameter("quantity");

        try {
            core().addIngredient(name, unit, parseDecimal(quantity));

            redirect(request, response, "/ingredients");

        } catch (ValidationException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            request.setAttribute("error", e.getMessage());
            request.setAttribute("name", name);
            request.setAttribute("unit", unit);
            request.setAttribute("quantity", quantity);

            forward(request, response, "ingredients/form");
        }
    }
}
