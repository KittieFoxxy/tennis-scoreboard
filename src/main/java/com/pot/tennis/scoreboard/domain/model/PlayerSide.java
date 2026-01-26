package com.pot.tennis.scoreboard.domain.model;

public enum PlayerSide {
    ONE,
    TWO;

    public PlayerSide opposite() {
        return this == ONE ? TWO : ONE;
    }
}
