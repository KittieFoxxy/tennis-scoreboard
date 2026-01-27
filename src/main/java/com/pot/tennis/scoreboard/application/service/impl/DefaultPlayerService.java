package com.pot.tennis.scoreboard.application.service.impl;

import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.application.service.PlayerService;
import com.pot.tennis.scoreboard.persistence.Queries_;
import org.hibernate.SessionFactory;

class DefaultPlayerService implements PlayerService {

    private final SessionFactory sessionFactory;

    DefaultPlayerService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Player findOrRegisterPlayer(String name) {
        return sessionFactory.fromTransaction(session -> {
            Player p = new Player();
            p.setName(name);

            try {
                session.persist(p);
                session.flush();
                return p;
            } catch (org.hibernate.exception.ConstraintViolationException e) {
                session.clear();
                return Queries_.findPlayerByName(session, name)
                        .orElseThrow(() -> e);
            }
        });
    }
}
