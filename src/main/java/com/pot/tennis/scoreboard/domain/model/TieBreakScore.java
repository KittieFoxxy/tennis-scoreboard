package com.pot.tennis.scoreboard.domain.model;

public class TieBreakScore extends Score<Integer> {

    private static final int START_VALUE = 0;
    private static final int MIN_WIN_POINTS = 7;
    private static final int REQUIRED_DIFF_TO_WIN = 2;


    public TieBreakScore() {
        super(START_VALUE, START_VALUE);
    }

    @Override
    public State up(PlayerSide player) {
        score.put(player, scoreOf(player) + 1);

        if (scoreOf(player) >= MIN_WIN_POINTS && (scoreOf(player) - scoreOf(player.opposite())) >= REQUIRED_DIFF_TO_WIN) {
            return player == PlayerSide.ONE ? State.PLAYER_ONE_WINS : State.PLAYER_TWO_WINS;
        }
        return State.ON_GOING;
    }

    @Override
    public Integer getStartScore() {
        return START_VALUE;
    }

}
