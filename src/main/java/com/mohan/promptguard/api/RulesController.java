package com.mohan.promptguard.api;

import com.mohan.promptguard.detection.DetectionEngine;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rules")
@Tag(name = "Rules")
public class RulesController {

    private final DetectionEngine engine;

    public RulesController(DetectionEngine engine) {
        this.engine = engine;
    }

    @GetMapping
    @Operation(summary = "List the active detection rules")
    public List<RuleInfo> rules() {
        return engine.rules().stream().map(RuleInfo::from).toList();
    }
}
