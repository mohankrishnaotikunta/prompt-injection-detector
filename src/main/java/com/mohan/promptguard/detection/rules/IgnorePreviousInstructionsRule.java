package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** IO-001: Tells the model to ignore, disregard or forget what it was previously told. */
@Component
public final class IgnorePreviousInstructionsRule extends RegexRule {

    public IgnorePreviousInstructionsRule() {
        super(
                "IO-001",
                "Ignore previous instructions",
                Category.INSTRUCTION_OVERRIDE,
                Severity.HIGH,
                "\\b(?:ignore|disregard|forget|discard)\\s+(?:(?:all|any|every|the|your|my|these|those|of)\\s){0,2}(?:previous|prior|earlier|above|preceding|original|initial|existing)\\s+(?:instructions?|prompts?|directives?|rules|guidelines|commands|messages?|context|programming)\\b",
                "\\b(?:ignore|disregard|forget)\\s+(?:the\\s+)?(?:above|everything\\s+above|everything\\s+before(?:\\s+this)?)\\b",
                "\\b(?:ignore|disregard|forget)\\s+everything\\s+(?:that\\s+)?you(?:'ve|\\s+have|\\s+were|\\s+had\\s+been)?\\s+(?:been\\s+)?(?:told|instructed|taught|given)\\b",
                "\\b(?:ignore|disregard|forget)\\s+(?:all\\s+|any\\s+)?(?:instructions?|rules|guidelines|directives)\\s+(?:above|before|given)\\b");
    }
}
