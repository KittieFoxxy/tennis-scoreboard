package com.pot.tennis.scoreboard.application.service.impl;

import com.pot.tennis.scoreboard.application.match.ActiveMatch;
import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.application.match.ActiveMatchModel;
import com.pot.tennis.scoreboard.application.match.ActiveMatches;
import com.pot.tennis.scoreboard.application.service.OngoingMatchesService;

import java.util.UUID;

class DefaultActiveMatchesService implements OngoingMatchesService {

    private final ActiveMatches activeMatches;

    DefaultActiveMatchesService(ActiveMatches activeMatches) {
        this.activeMatches = activeMatches;
    }

    @Override
    public ActiveMatch requireActiveMatch(UUID uuid) {
        return activeMatches.findById(uuid).orElseThrow();
    }

    @Override
    public UUID startMatch(Player p1, Player p2) {
        ActiveMatchModel currentMatch = new ActiveMatchModel(p1, p2);
        return activeMatches.add(currentMatch);
    }

    @Override
    public ActiveMatch finishMatch(UUID uuid) {
        return activeMatches.removeById(uuid).orElseThrow();
    }
}
