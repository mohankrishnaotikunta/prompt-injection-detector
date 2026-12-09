package com.mohan.promptguard.detection;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import java.util.Optional;

/**
 * One detection heuristic. Implementations must be stateless and thread-safe: a single instance
 * is shared across all requests.
 */
public interface DetectionRule {

    String id();

    String name();

    Category category();

    Severity severity();

    /** Contribution to the risk score. Defaults to the weight of the rule's severity. */
    default int weight() {
        return severity().weight();
    }

    /**
     * @param normalizedPrompt prompt after {@link PromptNormalizer} (lower-case, NFKC, single spaces,
     *                         no zero-width characters)
     * @return the first match, with offsets into {@code normalizedPrompt}, or empty
     */
    Optional<RuleMatch> evaluate(String normalizedPrompt);
}
