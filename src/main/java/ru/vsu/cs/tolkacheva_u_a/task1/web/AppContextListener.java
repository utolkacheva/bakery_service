package ru.vsu.cs.tolkacheva_u_a.task1.web;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import ru.vsu.cs.tolkacheva_u_a.task1.config.BakeryCoreFactory;
import ru.vsu.cs.tolkacheva_u_a.task1.core.BakeryCore;

@WebListener
public class AppContextListener implements ServletContextListener {

    public static final String BAKERY_CORE_ATTRIBUTE = "bakeryCore";

    @Override
    public void contextInitialized(ServletContextEvent event) {
        BakeryCore core = BakeryCoreFactory.create();

        event.getServletContext()
                .setAttribute(BAKERY_CORE_ATTRIBUTE, core);
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        event.getServletContext()
                .removeAttribute(BAKERY_CORE_ATTRIBUTE);
    }
}
