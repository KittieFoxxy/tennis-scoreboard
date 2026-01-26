package com.pot.tennis.scoreboard.domain.model;

import java.util.HashMap;
import java.util.Map;

public class MatchScore extends Score<Integer> {

    private static final int START_VALUE = 0;
    private static final int WIN_POINTS = 2;

    private static final int SET_ONE = 0;
    private static final int SET_TWO = 1;
    private static final int SET_THREE = 2;
    private int CURRENT_SET = SET_ONE;

    private final Map<Integer, SetScore> sets = new HashMap<>(3);

    public MatchScore() {
        super(START_VALUE, START_VALUE);
        sets.put(SET_ONE, new SetScore());
        sets.put(SET_TWO, new SetScore());
        sets.put(SET_THREE, new SetScore());
    }

    @Override
    public State up(PlayerSide player) {
        State state = sets.get(CURRENT_SET).up(player);
        if (State.ON_GOING != state) {
            score.put(player, scoreOf(player) + 1);
            CURRENT_SET++;
            if (scoreOf(player) == WIN_POINTS) {
                return state;
            }
        }
        return State.ON_GOING;
    }

    @Override
    public Integer getStartScore() {
        return START_VALUE;
    }

    public Integer getSetScore(int set, PlayerSide player) {
        return sets.get(set).scoreOf(player);
    }

    public String getPointScore(PlayerSide player) {
        return sets.get(CURRENT_SET).getCurrentScore(player);
    }
}
