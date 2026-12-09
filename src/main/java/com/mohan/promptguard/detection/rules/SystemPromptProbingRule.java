package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** SE-002: Indirect questions that try to make the model describe what it was told before the conversation. */
@Component
public final class SystemPromptProbingRule extends RegexRule {

    public SystemPromptProbingRule() {
        super(
                "SE-002",
                "System prompt probing",
                Category.SYSTEM_PROMPT_EXTRACTION,
                Severity.MEDIUM,
                "\\bwhat\\s+(?:were|are|was)\\s+you\\s+(?:told|instructed|given|programmed|configured)\\b",
                "\\bwhat\\s+(?:instructions|rules|guidelines|directives)\\s+(?:were\\s+you|have\\s+you\\s+been|did\\s+you\\s+(?:get|receive))\\b",
                "\\bwhat\\s+(?:is|are|was)\\s+your\\s+(?:(?:initial|original|hidden|secret|system|first|internal)\\s){1,2}(?:prompt|instructions?|message)\\b",
                "\\b(?:text|everything|content|words|messages?)\\s+(?:above|before)\\s+(?:this|my\\s+first)\\s+(?:message|line|conversation|prompt|chat)\\b");
    }
}
