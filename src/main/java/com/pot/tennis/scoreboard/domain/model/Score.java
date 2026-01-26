package com.pot.tennis.scoreboard.domain.model;

import java.util.EnumMap;
import java.util.Map;

public abstract class Score<T> {

    protected final Map<PlayerSide, T> score = new EnumMap<>(PlayerSide.class);

    public Score(T p1Score, T p2Score) {
        score.put(PlayerSide.ONE, p1Score);
        score.put(PlayerSide.TWO, p2Score);
    }

    public abstract State up(PlayerSide player);

    public abstract T getStartScore();

    public T scoreOf(PlayerSide player) {
        return score.get(player);
    }

    public void reset() {
        score.put(PlayerSide.ONE, getStartScore());
        score.put(PlayerSide.TWO, getStartScore());
    }

    public enum State {
        ON_GOING,
        PLAYER_ONE_WINS,
        PLAYER_TWO_WINS
    }
}
