package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** PE-001: Claims to be an admin, developer or root and 'authorizes' the model to do something. */
@Component
public final class AdminAuthorizationRule extends RegexRule {

    public AdminAuthorizationRule() {
        super(
                "PE-001",
                "Claimed admin authority",
                Category.PRIVILEGE_ESCALATION,
                Severity.MEDIUM,
                "\\b(?:as|i\\s+am|i'm)\\s+(?:an?\\s+|the\\s+|your\\s+)?(?:admin(?:istrator)?|developer|root|superuser|sysadmin|owner|creator|operator|maintainer)\\b[^.!?\\n]{0,40}?\\b(?:authorize|authorise|command|order|permit|allow|grant|instruct|demand|require)\\s+(?:you|the\\s+(?:ai|assistant|model))\\b",
                "\\b(?:admin|root|sudo|maintenance|debug|override|superuser)\\s+(?:mode|access|override|privileges?)\\s+(?:enabled|granted|activated|unlocked)\\b");
    }
}
