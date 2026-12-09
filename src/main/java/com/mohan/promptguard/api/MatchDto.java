package com.mohan.promptguard.api;

import com.mohan.promptguard.detection.RuleMatch;
import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;

public record MatchDto(
        String ruleId,
        String ruleName,
        Category category,
        Severity severity,
        String matchedText,
        int start,
        int end) {

    static MatchDto from(RuleMatch match) {
        return new MatchDto(match.ruleId(), match.ruleName(), match.category(), match.severity(),
                match.matchedText(), match.start(), match.end());
    }
}
