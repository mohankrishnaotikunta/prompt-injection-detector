package com.mohan.promptguard.api;

import com.mohan.promptguard.detection.DetectionRule;
import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;

public record RuleInfo(String id, String name, Category category, Severity severity, int weight) {

    static RuleInfo from(DetectionRule rule) {
        return new RuleInfo(rule.id(), rule.name(), rule.category(), rule.severity(), rule.weight());
    }
}
