package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.io.IOException;

@WebServlet("/products/new")
public class ProductAddServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        forward(request, response, "products/form");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String category = request.getParameter("category");
        String price = request.getParameter("price");

        try {
            core().addProduct(name, category, parseDecimal(price));

            redirect(request, response, "/products");

        } catch (ValidationException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            request.setAttribute("error", e.getMessage());
            request.setAttribute("name", name);
            request.setAttribute("category", category);
            request.setAttribute("price", price);

            forward(request, response, "products/form");
        }
    }
}
