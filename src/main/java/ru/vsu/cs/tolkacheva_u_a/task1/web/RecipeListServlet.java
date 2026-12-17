package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Product;
import ru.vsu.cs.tolkacheva_u_a.task1.entity.Ingredient;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@WebServlet("/recipes")
public class RecipeListServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        Map<UUID, Product> productsById = new HashMap<>();

        for (Product product : core().getProducts()) {
            productsById.put(product.getId(), product);
        }

        Map<UUID, Ingredient> ingredientsById = new HashMap<>();

        for (Ingredient ingredient : core().getIngredients()) {
            ingredientsById.put(ingredient.getId(), ingredient);
        }

        request.setAttribute("productsById", productsById);
        request.setAttribute("ingredientsById", ingredientsById);
        request.setAttribute("recipes", core().getRecipes());

        forward(request, response, "recipes/list");
    }
}
