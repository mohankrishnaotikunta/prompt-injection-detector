package com.mohan.promptguard.detection;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;

/**
 * A single rule hit.
 *
 * <p>When a rule returns a match, {@code start}/{@code end}/{@code matchedText} refer to the
 * <em>normalized</em> prompt. {@link DetectionEngine} rewrites them to point into the original prompt.
 *
 * @param end exclusive
 */
public record RuleMatch(
        String ruleId,
        String ruleName,
        Category category,
        Severity severity,
        int weight,
        String matchedText,
        int start,
        int end) {

    /** Same match, re-anchored to a span of the original prompt. */
    public RuleMatch withSpan(String text, int newStart, int newEnd) {
        return new RuleMatch(ruleId, ruleName, category, severity, weight, text, newStart, newEnd);
    }
}
