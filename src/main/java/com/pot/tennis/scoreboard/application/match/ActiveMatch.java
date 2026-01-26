package com.pot.tennis.scoreboard.application.match;

import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.domain.model.MatchScore;
import com.pot.tennis.scoreboard.domain.model.PlayerSide;

public record ActiveMatch(Player player1, Player player2, MatchScore score) {

    public Player winner(PlayerSide player) {
        return player == PlayerSide.ONE ? player1 : player2;
    }
}
