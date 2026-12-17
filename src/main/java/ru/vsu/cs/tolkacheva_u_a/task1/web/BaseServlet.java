package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;
import ru.vsu.cs.tolkacheva_u_a.task1.ex.ValidationException;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.UUID;

public abstract class BaseServlet extends HttpServlet {

    private BakeryCore core;

    @Override
    public void init() throws ServletException {
        Object attribute = getServletContext()
                .getAttribute(AppContextListener.BAKERY_CORE_ATTRIBUTE);

        if (!(attribute instanceof BakeryCore bakeryCore)) {
            throw new ServletException("Ядро приложения не инициализировано.");
        }

        core = bakeryCore;
    }

    protected BakeryCore core() {
        return core;
    }

    @Override
    protected void service(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        super.service(request, response);
    }

    protected UUID parseUuid(String value) {
        if (value == null || value.isBlank()) {
            throw new ValidationException("Не указан ID.");
        }

        try {
            return UUID.fromString(value.trim());
        } catch (IllegalArgumentException e) {
            throw new ValidationException("Некорректный ID.");
        }
    }

    protected BigDecimal parseDecimal(String value) {
        if (value == null || value.isBlank()) {
            throw new ValidationException("Не указано число.");
        }

        try {
            return new BigDecimal(value.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new ValidationException("Некорректное число.");
        }
    }

    protected int parseInt(String value) {
        if (value == null || value.isBlank()) {
            throw new ValidationException("Не указано целое число.");
        }

        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException("Некорректное целое число.");
        }
    }

    protected void forward(HttpServletRequest request,
                           HttpServletResponse response,
                           String view)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/" + view + ".jsp")
                .forward(request, response);
    }

    protected void redirect(HttpServletRequest request,
                            HttpServletResponse response,
                            String path) throws IOException {

        response.sendRedirect(request.getContextPath() + path);
    }
}
