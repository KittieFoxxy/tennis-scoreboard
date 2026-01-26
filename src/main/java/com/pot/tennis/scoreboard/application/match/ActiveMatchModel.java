package com.pot.tennis.scoreboard.application.match;

import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.domain.model.MatchScore;
import com.pot.tennis.scoreboard.domain.model.PlayerSide;

public class ActiveMatchModel {

    private final Player player1;
    private final Player player2;
    private final MatchScore score;

    public ActiveMatchModel(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.score = new MatchScore();
    }

    public Player player(PlayerSide player) {
        return player == PlayerSide.ONE ? this.player1 : player2;
    }

    public MatchScore score() {
        return score;
    }

}
