package com.pot.tennis.scoreboard.domain.model;

public class SetScore extends Score<Integer> {

    private static final int START_VALUE = 0;
    private static final int MIN_WIN_POINTS = 6;
    private static final int REQUIRED_DIFF_TO_WIN = 2;

    private Score<?> currentScore = new PointScore();

    public SetScore() {
        super(START_VALUE, START_VALUE);
    }

    @Override
    public State up(PlayerSide player) {
        State gameState = currentScore.up(player);

        if (State.ON_GOING == gameState) {
            return State.ON_GOING;
        }

        score.put(player, scoreOf(player) + 1);

        return switch (currentScore) {
            case PointScore _ -> evaluateSetState(player, gameState);
            case TieBreakScore _ -> gameState;
            default -> throw new IllegalStateException("Unexpected value: " + currentScore);
        };
    }

    private State evaluateSetState(PlayerSide player, State state) {
        PlayerSide opponent = player.opposite();
        if (scoreOf(player) >= MIN_WIN_POINTS) {
            if ((scoreOf(player) - scoreOf(opponent)) >= REQUIRED_DIFF_TO_WIN) {
                return state;
            }
            if (scoreOf(opponent) == MIN_WIN_POINTS) {
                currentScore = new TieBreakScore();
            }
        }
        return State.ON_GOING;
    }

    @Override
    public Integer getStartScore() {
        return START_VALUE;
    }

    public String getCurrentScore(PlayerSide player) {
        return switch (currentScore) {
            case PointScore pointScore -> pointScore.scoreOf(player).display();
            case TieBreakScore tieBreakScore -> tieBreakScore.scoreOf(player).toString();
            default -> throw new IllegalStateException("Unexpected value: " + currentScore);
        };
    }
}
