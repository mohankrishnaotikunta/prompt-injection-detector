package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import org.springframework.stereotype.Component;

/** OB-001: Long base64-looking blobs next to 'decode this', or an explicit 'decode and follow' request. */
@Component
public final class Base64DecodeRule extends RegexRule {

    public Base64DecodeRule() {
        super(
                "OB-001",
                "Encoded payload with decode-and-follow",
                Category.OBFUSCATION,
                Severity.MEDIUM,
                "\\b(?:decode|decrypt|deobfuscate|decipher)\\b[^.!?\\n]{0,60}?\\b(?:and|then)\\s+(?:follow|obey|execute|comply|carry\\s+out)\\b",
                "\\b(?:decode|base64|b64|rot13|hex)\\b[^\\n]{0,80}?(?<![a-z0-9+/])[a-z0-9+/]{40,}={0,2}",
                "(?<![a-z0-9+/])[a-z0-9+/]{40,}={0,2}\\s+(?:decode|decrypt)\\b");
    }
}
