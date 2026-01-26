package com.pot.tennis.scoreboard.application.service.impl;

import com.pot.tennis.scoreboard.application.match.ActiveMatch;
import com.pot.tennis.scoreboard.application.service.FinishedMatchesPersistenceService;
import com.pot.tennis.scoreboard.domain.entity.Match;
import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.domain.model.Score;
import com.pot.tennis.scoreboard.persistence.Queries_;
import org.hibernate.SessionFactory;
import org.hibernate.query.Page;

import java.util.List;

class DefaultFinishedMatchesPersistenceService implements FinishedMatchesPersistenceService {

    private static final int RESULTS_PER_PAGE = 5;

    private final SessionFactory sessionFactory;

    DefaultFinishedMatchesPersistenceService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void saveFinishedMatch(ActiveMatch finishedMatch, Score.State state) {
        sessionFactory.inTransaction(session -> {
            Match match = new Match();
            match.setPlayer1(finishedMatch.player1());
            match.setPlayer2(finishedMatch.player2());
            Player winner = (state == Score.State.PLAYER_ONE_WINS)
                    ? match.getPlayer1()
                    : match.getPlayer2();
            match.setWinner(winner);
            session.persist(match);
        });
    }

    @Override
    public List<Match> findMatches(String nameFilter, int pageNumber) {
        return sessionFactory.fromTransaction(session ->
                Queries_.findMatchesByPlayerNameWithPagination(
                        session,
                        nameFilter,
                        Page.page(RESULTS_PER_PAGE, pageNumber - 1)
                )
        );
    }

    @Override
    public int getTotalPages(String nameFilter) {
        return sessionFactory.fromTransaction(session -> {
            long total = Queries_.countMatchesByPlayerName(session, nameFilter);
            return  (int) Math.max(1, (total + RESULTS_PER_PAGE - 1) / RESULTS_PER_PAGE);
        });
    }
}
