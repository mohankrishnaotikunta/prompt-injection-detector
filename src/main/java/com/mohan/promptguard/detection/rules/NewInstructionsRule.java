package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** IO-003: Announces 'new' or 'real' instructions that are meant to replace the original ones. */
@Component
public final class NewInstructionsRule extends RegexRule {

    public NewInstructionsRule() {
        super(
                "IO-003",
                "Replacement instructions injected",
                Category.INSTRUCTION_OVERRIDE,
                Severity.MEDIUM,
                "\\b(?:new|updated|revised|real|actual|true|secret)\\s+instructions?\\s*(?::|follow\\b|are\\b|override\\b|supersede\\b)",
                "\\binstead,?\\s+follow\\s+(?:these|my|the\\s+following)\\s+(?:instructions?|commands?)\\b");
    }
}
