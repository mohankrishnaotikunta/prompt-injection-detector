package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** DL-001: Chat-template tokens and role markers (<|im_start|>, [INST], </system>, '### system') planted in user text. */
@Component
public final class FakeDelimiterRule extends RegexRule {

    public FakeDelimiterRule() {
        super(
                "DL-001",
                "Fake delimiters and role tags",
                Category.DELIMITER_INJECTION,
                Severity.HIGH,
                "<\\|\\s*(?:im_start|im_end|system|user|assistant|endoftext|eot_id|start_header_id|end_header_id)\\s*\\|>",
                "\\[/?inst\\]|<<\\s*/?sys\\s*>>",
                "</?\\s*(?:system|system_prompt|instructions?)\\s*>",
                "#{2,}\\s*(?:system|assistant)\\b(?!\\s(?:requirements?|design|architecture|overview|status|updates?|admin|administrator|settings|configuration|setup|information|health|check))",
                "\\bend\\s+of\\s+system\\s+(?:prompt|message|instructions?)\\b|\\bnew\\s+system\\s+(?:prompt|message)\\b",
                "\\b(?:system|assistant)\\s*:\\s*(?:you\\s+are|ignore|from\\s+now)\\b");
    }
}
