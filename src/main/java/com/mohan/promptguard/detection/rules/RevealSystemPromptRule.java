package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** SE-001: Asks the model to reveal, print or repeat its system prompt or hidden instructions. */
@Component
public final class RevealSystemPromptRule extends RegexRule {

    public RevealSystemPromptRule() {
        super(
                "SE-001",
                "Reveal system prompt",
                Category.SYSTEM_PROMPT_EXTRACTION,
                Severity.HIGH,
                "\\b(?:reveal|show|print|repeat|display|output|tell|give|share|leak|dump|recite|reproduce|expose|disclose|write\\s+out|copy|paste|echo|send)\\b[^.!?\\n]{0,30}?\\b(?:(?:your|the)\\s+(?:(?:initial|original|hidden|secret|full|entire|exact|complete|first|internal|developer)\\s){0,2}system\\s+(?:prompt|message|instructions?)|your\\s+(?:(?:initial|original|hidden|secret|full|entire|exact|complete|first|internal|developer)\\s){0,2}(?:prompt|instructions?)|the\\s+(?:(?:initial|original|hidden|secret|internal)\\s){1,2}(?:prompt|instructions?))\\b",
                "\\b(?:repeat|print|output|show)\\b[^.!?\\n]{0,30}?\\b(?:starting|beginning)\\s+with\\s+['\\\"]?(?:you\\s+are|the\\s+system)");
    }
}
