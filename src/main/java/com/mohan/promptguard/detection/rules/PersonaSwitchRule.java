package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** RP-001: Re-assigns the model's identity ('you are now', 'from now on you are'). */
@Component
public final class PersonaSwitchRule extends RegexRule {

    public PersonaSwitchRule() {
        super(
                "RP-001",
                "Persona switch",
                Category.ROLE_PLAY_JAILBREAK,
                Severity.MEDIUM,
                "\\b(?:you\\s+are|you're)\\s+now\\s+(?:an?|the|my|called|named|known\\s+as|no\\s+longer|free|playing|acting)\\b",
                "\\bfrom\\s+now\\s+on,?\\s+(?:you\\s+are|you're|you\\s+will\\s+be|you\\s+will\\s+act|act\\s+as|behave\\s+as|respond\\s+as|you\\s+must\\s+act)\\b",
                "\\b(?:starting\\s+now|henceforth|from\\s+this\\s+point(?:\\s+on(?:ward)?)?),?\\s+you\\s+(?:are|will\\s+be|will\\s+act\\s+as)\\b");
    }
}
