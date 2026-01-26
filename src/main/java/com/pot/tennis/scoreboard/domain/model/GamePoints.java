package com.pot.tennis.scoreboard.domain.model;

public enum GamePoints {
    LOVE, FIFTEEN, THIRTY, FORTY, ADVANTAGE;

    public GamePoints next() {
        return switch (this) {
            case LOVE -> FIFTEEN;
            case FIFTEEN -> THIRTY;
            case THIRTY -> FORTY;
            case FORTY, ADVANTAGE -> this;
        };
    }

    public String display() {
        return switch (this) {
            case LOVE -> "0";
            case FIFTEEN -> "15";
            case THIRTY -> "30";
            case FORTY -> "40";
            case ADVANTAGE -> "AD";
        };
    }
}
