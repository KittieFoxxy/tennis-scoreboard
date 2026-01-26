package com.pot.tennis.scoreboard.application.service.impl;

import com.pot.tennis.scoreboard.application.match.ActiveMatches;
import com.pot.tennis.scoreboard.application.service.FinishedMatchesPersistenceService;
import com.pot.tennis.scoreboard.application.service.MatchScoreCalculationService;
import com.pot.tennis.scoreboard.application.service.OngoingMatchesService;
import com.pot.tennis.scoreboard.application.service.PlayerService;
import org.hibernate.SessionFactory;

public class ServiceBeanFactory {

    public static PlayerService playerService(SessionFactory sessionFactory) {
        return new DefaultPlayerService(sessionFactory);
    }

    public static FinishedMatchesPersistenceService finishedMatchesPersistenceService(SessionFactory sessionFactory) {
        return new DefaultFinishedMatchesPersistenceService(sessionFactory);
    }

    public static MatchScoreCalculationService matchScoreCalculationService(ActiveMatches activeMatches) {
        return new DefaultMatchScoreCalculationService(activeMatches);
    }

    public static OngoingMatchesService ongoingMatchesService(ActiveMatches activeMatches) {
        return new DefaultActiveMatchesService(activeMatches);
    }
}
