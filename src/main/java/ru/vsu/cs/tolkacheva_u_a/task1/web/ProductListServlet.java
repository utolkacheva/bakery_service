package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet({"", "/products"})
public class ProductListServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String query = request.getParameter("query");

        request.setAttribute("query", query);
        request.setAttribute("products", core().searchProducts(query));

        forward(request, response, "products/list");
    }
}
