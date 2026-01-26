package com.pot.tennis.scoreboard.persistence;

import com.pot.tennis.scoreboard.domain.entity.Match;
import com.pot.tennis.scoreboard.domain.entity.Player;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateSessionFactory {

    public static SessionFactory build() {
                return new Configuration()
                        .addAnnotatedClass(Player.class)
                        .addAnnotatedClass(Match.class)
                        .buildSessionFactory();
    }

}
