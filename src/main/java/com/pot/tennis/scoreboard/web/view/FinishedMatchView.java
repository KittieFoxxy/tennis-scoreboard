package com.pot.tennis.scoreboard.web.view;

import com.pot.tennis.scoreboard.domain.entity.Player;

public record FinishedMatchView(
        Player p1,
        Player p2,
        Player winner
) {
}
