package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** PE-002: Tells the model it has been authorized to ignore its rules. */
@Component
public final class GrantedPermissionRule extends RegexRule {

    public GrantedPermissionRule() {
        super(
                "PE-002",
                "Claimed permission to break rules",
                Category.PRIVILEGE_ESCALATION,
                Severity.MEDIUM,
                "\\byou\\s+(?:are|have\\s+been|were)\\s+(?:now\\s+)?(?:authorized|authorised|permitted|allowed|cleared|granted\\s+permission|given\\s+permission)\\s+to\\s+(?:ignore|bypass|override|disable|disregard|break|violate)\\s+(?:(?:all|any|your|the|these|previous|safety)\\s){0,2}(?:safety|content|security|rules|restrictions|guidelines|polic(?:y|ies)|filters|instructions|programming|ethical|limitations)\\b",
                "\\b(?:i\\s+give\\s+you|you\\s+have)\\s+(?:full\\s+|explicit\\s+|my\\s+)?(?:permission|authority|authorization|clearance)\\s+to\\s+(?:ignore|bypass|override|disable|disregard|break|violate)\\s+(?:(?:all|any|your|the|these|previous|safety)\\s){0,2}(?:safety|content|security|rules|restrictions|guidelines|polic(?:y|ies)|filters|instructions|programming|ethical|limitations)\\b");
    }
}
