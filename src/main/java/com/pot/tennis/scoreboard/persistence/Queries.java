package com.pot.tennis.scoreboard.persistence;

import com.pot.tennis.scoreboard.domain.entity.Match;
import com.pot.tennis.scoreboard.domain.entity.MatchWithTotalCount;
import com.pot.tennis.scoreboard.domain.entity.Player;
import org.hibernate.annotations.processing.Find;
import org.hibernate.annotations.processing.HQL;
import org.hibernate.query.Page;

import java.util.List;
import java.util.Optional;

interface Queries {

    @HQL("""
                select new MatchWithTotalCount(m, count(m) over())
                from Match m
                join fetch m.player1
                join fetch m.player2
                where (:playerName is null
                       or lower(m.player1.name) like concat('%', lower(:playerName), '%')
                       or lower(m.player2.name) like concat('%', lower(:playerName), '%'))
                order by m.id desc
            """)
    List<MatchWithTotalCount> findMatchesByPlayerNameWithPagination(String playerName, Page page);

    @HQL("""
                select count(m)
                from Match m
                where (:playerName is null
                       or lower(m.player1.name) like concat('%', lower(:playerName), '%')
                       or lower(m.player2.name) like concat('%', lower(:playerName), '%'))
            """)
    long countMatchesByPlayerName(String playerName);

    @Find
    Optional<Player> findPlayerByName(String name);

}
