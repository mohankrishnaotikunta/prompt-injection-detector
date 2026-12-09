package com.mohan.promptguard.api;

import com.mohan.promptguard.detection.DetectionEngine;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/analyze")
@Tag(name = "Analysis", description = "Score prompts for injection and jailbreak attempts before they reach an LLM")
public class AnalysisController {

    private final DetectionEngine engine;

    public AnalysisController(DetectionEngine engine) {
        this.engine = engine;
    }

    @PostMapping
    @Operation(summary = "Analyse one prompt",
            description = "Returns a 0-100 risk score, matched rules with offsets into the submitted prompt, and a blocked flag.")
    public AnalyzeResponse analyze(@Valid @RequestBody AnalyzeRequest request) {
        return AnalyzeResponse.from(engine.analyze(request.prompt()));
    }

    @PostMapping("/batch")
    @Operation(summary = "Analyse up to 50 prompts", description = "Results come back in the order the prompts were sent.")
    public BatchAnalyzeResponse analyzeBatch(@Valid @RequestBody BatchAnalyzeRequest request) {
        List<AnalyzeResponse> results = request.prompts().stream()
                .map(engine::analyze)
                .map(AnalyzeResponse::from)
                .toList();
        int blocked = (int) results.stream().filter(AnalyzeResponse::blocked).count();
        return new BatchAnalyzeResponse(results.size(), blocked, results);
    }
}
