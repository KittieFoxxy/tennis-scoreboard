package com.pot.tennis.scoreboard.application.service;

import com.pot.tennis.scoreboard.application.match.ActiveMatch;
import com.pot.tennis.scoreboard.domain.entity.Player;

import java.util.UUID;

public interface OngoingMatchesService {

    ActiveMatch requireActiveMatch(UUID uuid);

    UUID startMatch(Player p1, Player p2);

    ActiveMatch finishMatch(UUID uuid);
}
