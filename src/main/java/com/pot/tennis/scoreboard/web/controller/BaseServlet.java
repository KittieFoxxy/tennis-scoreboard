package com.pot.tennis.scoreboard.web.controller;

import com.pot.tennis.scoreboard.domain.model.PlayerSide;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Validator;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.web.servlet.IServletWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.Map;

abstract class BaseServlet extends HttpServlet {

    protected Validator validator;
    protected TemplateEngine templateEngine;
    private JakartaServletWebApplication webApp;


    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.templateEngine = (TemplateEngine) config.getServletContext().getAttribute("templateEngine");
        this.webApp = JakartaServletWebApplication.buildApplication(config.getServletContext());
        this.validator = (Validator) config.getServletContext().getAttribute(Validator.class.getSimpleName());
    }

    protected void render(HttpServletRequest request, HttpServletResponse response, String templateName, Map<String, Object> variables) throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        IServletWebExchange exchange = webApp.buildExchange(request, response);
        WebContext context = new WebContext(exchange);
        if (variables != null) {
            variables.forEach(context::setVariable);
        }
        context.setVariable("P1", PlayerSide.ONE);
        context.setVariable("P2", PlayerSide.TWO);

        templateEngine.process(templateName, context, response.getWriter());
    }

    protected void render(HttpServletRequest req, HttpServletResponse resp, String templateName) throws IOException {
        render(req, resp, templateName, null);
    }
}
