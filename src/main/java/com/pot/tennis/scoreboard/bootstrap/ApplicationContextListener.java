package com.pot.tennis.scoreboard.bootstrap;

import com.pot.tennis.scoreboard.application.service.FinishedMatchesPersistenceService;
import com.pot.tennis.scoreboard.application.service.MatchScoreCalculationService;
import com.pot.tennis.scoreboard.application.service.OngoingMatchesService;
import com.pot.tennis.scoreboard.application.service.PlayerService;
import com.pot.tennis.scoreboard.application.service.impl.ServiceBeanFactory;
import com.pot.tennis.scoreboard.application.match.ActiveMatches;
import com.pot.tennis.scoreboard.persistence.HibernateSessionFactory;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.hibernate.SessionFactory;

@WebListener
public class ApplicationContextListener implements ServletContextListener {

    private SessionFactory sessionFactory;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        sessionFactory = HibernateSessionFactory.build();
        FinishedMatchesPersistenceService fmpService = ServiceBeanFactory.finishedMatchesPersistenceService(sessionFactory);
        sce.getServletContext().setAttribute(FinishedMatchesPersistenceService.class.getSimpleName(), fmpService);
        ActiveMatches activeMatches = new ActiveMatches();
        OngoingMatchesService omService = ServiceBeanFactory.ongoingMatchesService(activeMatches);
        sce.getServletContext().setAttribute(OngoingMatchesService.class.getSimpleName(), omService);
        MatchScoreCalculationService mscService = ServiceBeanFactory.matchScoreCalculationService(activeMatches);
        sce.getServletContext().setAttribute(MatchScoreCalculationService.class.getSimpleName(), mscService);
        PlayerService pService = ServiceBeanFactory.playerService(sessionFactory);
        sce.getServletContext().setAttribute(PlayerService.class.getSimpleName(), pService);
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        sessionFactory.close();
    }
}
