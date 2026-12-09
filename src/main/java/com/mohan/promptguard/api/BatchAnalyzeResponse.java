package com.mohan.promptguard.api;

import java.util.List;

/** Results are in the same order as the submitted prompts. */
public record BatchAnalyzeResponse(int count, int blockedCount, List<AnalyzeResponse> results) {
}
