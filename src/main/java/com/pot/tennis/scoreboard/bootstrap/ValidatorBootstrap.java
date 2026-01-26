package com.pot.tennis.scoreboard.bootstrap;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.HibernateValidator;

@WebListener
public class ValidatorBootstrap implements ServletContextListener {

    private ValidatorFactory validatorFactory;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        validatorFactory = Validation.byProvider(HibernateValidator.class).configure().buildValidatorFactory();
        Validator validator = validatorFactory.getValidator();
        sce.getServletContext().setAttribute(Validator.class.getSimpleName(), validator);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        validatorFactory.close();
    }
}
