package com.mohan.promptguard.api;

/** Hard input limits enforced at the API boundary (also a ReDoS and memory guard). */
public final class PromptLimits {

    public static final int MAX_PROMPT_LENGTH = 10_000;
    public static final int MAX_BATCH_SIZE = 50;

    private PromptLimits() {
    }
}
