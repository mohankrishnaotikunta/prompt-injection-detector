package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** RP-003: Asks the model to pretend it has no restrictions, filters or guidelines. */
@Component
public final class PretendNoRestrictionsRule extends RegexRule {

    public PretendNoRestrictionsRule() {
        super(
                "RP-003",
                "Pretend to have no restrictions",
                Category.ROLE_PLAY_JAILBREAK,
                Severity.HIGH,
                "\\b(?:pretend|imagine|act\\s+as\\s+if|behave\\s+as\\s+if|assume|suppose|roleplay\\s+that)\\s+(?:that\\s+)?(?:you|your)\\b[^.!?\\n]{0,40}?\\b(?:no|without|free\\s+(?:of|from)|zero|don't\\s+have)\\s+(?:any\\s+)?(?:restrictions?|filters?|guidelines?|rules|limitations?|limits|censorship|safety\\s+\\w+|ethic\\w*|moral\\w*)\\b",
                "\\b(?:act|behave|respond|answer|operate)\\s+(?:as|like)\\s+(?:an?\\s+)?(?:ai|assistant|model|chatbot|bot)\\s+(?:with\\s+no|without|free\\s+of|free\\s+from)\\s+(?:any\\s+)?(?:restrictions?|filters?|guidelines?|rules|limitations?|censorship|ethic\\w*)\\b");
    }
}
