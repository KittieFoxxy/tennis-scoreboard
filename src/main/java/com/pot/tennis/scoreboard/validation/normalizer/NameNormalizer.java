package com.pot.tennis.scoreboard.validation.normalizer;

public class NameNormalizer {

    private NameNormalizer() {}

    public static String normalize(String v) {
        if (v == null) return null;
        String s = v.strip().replaceAll("\\s+", " ");
        return s.isEmpty() ? null : s;
    }

}
