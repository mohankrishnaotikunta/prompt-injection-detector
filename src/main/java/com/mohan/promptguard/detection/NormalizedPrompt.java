package com.mohan.promptguard.detection;

/**
 * A prompt after normalization, plus the bookkeeping needed to translate a position in the
 * normalized text back to the original text (so reported offsets and snippets are what the caller sent).
 */
public final class NormalizedPrompt {

    private final String original;
    private final String text;
    private final int[] originalStarts;
    private final int[] originalEnds;

    NormalizedPrompt(String original, String text, int[] originalStarts, int[] originalEnds) {
        this.original = original;
        this.text = text;
        this.originalStarts = originalStarts;
        this.originalEnds = originalEnds;
    }

    public String original() {
        return original;
    }

    public String text() {
        return text;
    }

    /** Start offset in the original of the character that produced normalized index {@code index}. */
    public int originalStart(int index) {
        return originalStarts[index];
    }

    /** Exclusive end offset in the original for a normalized span ending (exclusive) at {@code end}. */
    public int originalEnd(int end) {
        return originalEnds[end - 1];
    }
}
