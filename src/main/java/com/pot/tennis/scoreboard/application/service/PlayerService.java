package com.pot.tennis.scoreboard.application.service;

import com.pot.tennis.scoreboard.domain.entity.Player;

public interface PlayerService {

    Player findOrRegisterPlayer(String name);

}
