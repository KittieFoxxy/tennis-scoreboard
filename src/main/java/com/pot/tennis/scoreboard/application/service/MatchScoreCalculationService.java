package com.pot.tennis.scoreboard.application.service;

import com.pot.tennis.scoreboard.domain.model.PlayerSide;
import com.pot.tennis.scoreboard.domain.model.Score;

import java.util.UUID;

public interface MatchScoreCalculationService {

    Score.State pointWonBy(UUID matchId, PlayerSide player);
}
