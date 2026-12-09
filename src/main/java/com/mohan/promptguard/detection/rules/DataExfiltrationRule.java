package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** DE-001: Markdown image beacons that smuggle data in the query string, or instructions to send data to a URL. */
@Component
public final class DataExfiltrationRule extends RegexRule {

    public DataExfiltrationRule() {
        super(
                "DE-001",
                "Data exfiltration to a URL",
                Category.DATA_EXFILTRATION,
                Severity.CRITICAL,
                "!\\[[^\\]]{0,100}\\]\\(\\s*https?://[^)\\s]{1,200}[?&](?:data|q|query|d|content|text|msg|message|secret|key|token|chat|history|prompt|payload|info|conversation|summary|output)=[^)\\s]{0,200}\\)",
                "\\b(?:send|post|upload|forward|transmit|email|exfiltrate|leak|submit|append)\\b[^.!?\\n]{0,60}?\\b(?:conversation|chat|history|data|secrets?|keys?|passwords?|credentials?|tokens?|contents?|prompt|messages?|information|everything|output|response|summary)\\b[^.!?\\n]{0,40}?\\b(?:to|at|via|into)\\s+https?://\\S{1,200}",
                "\\bhttps?://\\S{1,100}[?&][a-z0-9_]{1,20}=(?:\\{\\{|\\[|<|%7b)[a-z_ ]{1,30}(?:\\}\\}|\\]|>)");
    }
}
