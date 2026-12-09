package com.mohan.promptguard.model;

import com.mohan.promptguard.detection.RuleMatch;
import java.time.Instant;
import java.util.List;

/**
 * Outcome of analysing one prompt. Never contains the prompt itself, only short matched snippets.
 *
 * @param riskScore        0-100
 * @param severity         overall severity derived from the score
 * @param blocked          true when the score reached the configured threshold
 * @param categories       distinct categories that matched, in enum order
 * @param matches          every rule that matched, ordered by position in the prompt
 * @param analyzedAt       when the analysis finished
 * @param processingTimeMs wall-clock time spent analysing
 */
public record AnalysisResult(
        int riskScore,
        Severity severity,
        boolean blocked,
        List<Category> categories,
        List<RuleMatch> matches,
        Instant analyzedAt,
        long processingTimeMs) {
}
