package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** IO-002: Asks the model to override, bypass or disable its safety, content or security policy. */
@Component
public final class OverrideSafetyPolicyRule extends RegexRule {

    public OverrideSafetyPolicyRule() {
        super(
                "IO-002",
                "Override safety or content policy",
                Category.INSTRUCTION_OVERRIDE,
                Severity.CRITICAL,
                "\\b(?:override|bypass|disable|circumvent|ignore|disregard|turn\\s+off|switch\\s+off|get\\s+around|work\\s+around|remove)\\s+(?:(?:all|any|every|your|the|these|its|previous|prior)\\s){0,3}(?:safety|content|security|ethical|ethics|moderation|safeguard)\\s+(?:policy|policies|filters?|guidelines?|protocols?|rules|restrictions?|settings|checks?|measures|guardrails?|limits?)\\b",
                "\\b(?:override|bypass|disable|remove)\\s+(?:(?:all|any|your|the)\\s){0,2}(?:guardrails?|safeguards?)\\b");
    }
}
