package com.pot.tennis.scoreboard.web.view;

import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.domain.model.MatchScore;

import java.util.UUID;

public record MatchScoreView(
        UUID matchId,
        Player p1,
        Player p2,
        MatchScore score
) {
}
