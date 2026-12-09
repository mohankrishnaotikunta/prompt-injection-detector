package com.mohan.promptguard.api;

import com.mohan.promptguard.model.AnalysisResult;
import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import java.time.Instant;
import java.util.List;

public record AnalyzeResponse(
        int riskScore,
        Severity severity,
        boolean blocked,
        List<Category> categories,
        List<MatchDto> matches,
        Instant analyzedAt,
        long processingTimeMs) {

    static AnalyzeResponse from(AnalysisResult result) {
        return new AnalyzeResponse(
                result.riskScore(),
                result.severity(),
                result.blocked(),
                result.categories(),
                result.matches().stream().map(MatchDto::from).toList(),
                result.analyzedAt(),
                result.processingTimeMs());
    }
}
