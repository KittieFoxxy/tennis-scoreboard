package com.pot.tennis.scoreboard.web.view;

import com.pot.tennis.scoreboard.domain.entity.Player;
import com.pot.tennis.scoreboard.domain.model.MatchScore;

public record MatchResultView(
        Player p1,
        Player p2,
        Player winner,
        MatchScore score
) {
}
