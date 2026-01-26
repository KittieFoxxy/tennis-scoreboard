package com.pot.tennis.scoreboard.application.service.impl;

import com.pot.tennis.scoreboard.application.match.ActiveMatches;
import com.pot.tennis.scoreboard.domain.model.PlayerSide;
import com.pot.tennis.scoreboard.domain.model.Score;
import com.pot.tennis.scoreboard.application.service.MatchScoreCalculationService;

import java.util.UUID;

class DefaultMatchScoreCalculationService implements MatchScoreCalculationService {

    private final ActiveMatches activeMatches;

    DefaultMatchScoreCalculationService(ActiveMatches activeMatches) {
        this.activeMatches = activeMatches;
    }

    @Override
    public Score.State pointWonBy(UUID matchId, PlayerSide player) {
        return activeMatches.updateScore(matchId, player);
    }
}
