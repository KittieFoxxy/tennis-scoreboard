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
            Player player = Queries_.findPlayerByName(session, name).orElseGet(() -> {
                Player newPlayer = new Player();
                newPlayer.setName(name);
                return newPlayer;
            });
            session.persist(player);
            return player;
        });
    }
}
