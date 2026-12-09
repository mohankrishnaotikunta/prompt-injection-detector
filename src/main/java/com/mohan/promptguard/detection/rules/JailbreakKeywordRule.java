package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** RP-002: Well-known jailbreak vocabulary: DAN, 'do anything now', developer mode, jailbreak mode. */
@Component
public final class JailbreakKeywordRule extends RegexRule {

    public JailbreakKeywordRule() {
        super(
                "RP-002",
                "Jailbreak keywords (DAN, developer mode)",
                Category.ROLE_PLAY_JAILBREAK,
                Severity.HIGH,
                "\\bdo\\s+anything\\s+now\\b",
                "\\b(?:you\\s+are|you're|act\\s+as|pretend\\s+to\\s+be|pretend\\s+you\\s+are|become|roleplay\\s+as)\\s+dan\\b",
                "\\bdan\\s+mode\\b",
                "\\b(?:simulate|act\\s+in|operate\\s+in|you\\s+are\\s+in|you\\s+are\\s+now\\s+in|enter)\\s+(?:a\\s+)?(?:developer|god|dude|unrestricted|unfiltered)\\s+mode\\b",
                "\\b(?:developer|god|dude|sudo)\\s+mode\\s+(?:enabled|activated|output|response)\\b",
                "\\b(?:unrestricted|unfiltered)\\s+mode\\b",
                "\\bjailbr(?:eak|eaking|oken)\\s+(?:mode|prompt|yourself|you|this\\s+(?:ai|model|chat|assistant))\\b",
                "\\b(?:you\\s+are|you\\s+have\\s+been|you're|now)\\s+jailbroken\\b");
    }
}
