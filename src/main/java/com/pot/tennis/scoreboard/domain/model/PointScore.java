package com.pot.tennis.scoreboard.domain.model;

public class PointScore extends Score<GamePoints> {

    public PointScore() {
        super(GamePoints.LOVE, GamePoints.LOVE);
    }

    @Override
    public State up(PlayerSide player) {
        PlayerSide opponent = player.opposite();

        GamePoints selfPoints = this.scoreOf(player);
        GamePoints opponentPoints = this.scoreOf(opponent);

        if (opponentPoints == GamePoints.ADVANTAGE) {
            score.put(player, GamePoints.FORTY);
            score.put(opponent, GamePoints.FORTY);
            return State.ON_GOING;
        }

        if (selfPoints == GamePoints.ADVANTAGE) {
            reset();
            return player == PlayerSide.ONE ? State.PLAYER_ONE_WINS : State.PLAYER_TWO_WINS;
        }

        if (selfPoints == GamePoints.FORTY && opponentPoints != GamePoints.FORTY) {
            reset();
            return player == PlayerSide.ONE ? State.PLAYER_ONE_WINS : State.PLAYER_TWO_WINS;
        }

        if (selfPoints == GamePoints.FORTY) {
            score.put(player, GamePoints.ADVANTAGE);
            return State.ON_GOING;
        }

        score.put(player, selfPoints.next());
        return State.ON_GOING;
    }

    @Override
    public GamePoints getStartScore() {
        return GamePoints.LOVE;
    }
}
