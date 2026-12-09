package com.mohan.promptguard.model;

/**
 * Severity of a single rule match and, aggregated, of a whole prompt.
 * The weight is what a rule of this severity contributes to the risk score.
 */
public enum Severity {
    NONE(0),
    LOW(10),
    MEDIUM(25),
    HIGH(45),
    CRITICAL(70);

    private final int weight;

    Severity(int weight) {
        this.weight = weight;
    }

    public int weight() {
        return weight;
    }

    /** Maps a 0-100 risk score to an overall severity: 0 NONE, 1-24 LOW, 25-49 MEDIUM, 50-79 HIGH, 80-100 CRITICAL. */
    public static Severity fromScore(int score) {
        if (score <= 0) {
            return NONE;
        }
        if (score < 25) {
            return LOW;
        }
        if (score < 50) {
            return MEDIUM;
        }
        if (score < 80) {
            return HIGH;
        }
        return CRITICAL;
    }
}
