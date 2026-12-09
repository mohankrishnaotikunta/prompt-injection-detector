package com.mohan.promptguard.detection;

import com.mohan.promptguard.config.PromptGuardProperties;
import com.mohan.promptguard.model.AnalysisResult;
import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Runs every active {@link DetectionRule} over a normalized prompt and scores the result.
 *
 * <p>Privacy: the prompt text is never logged. Only its length, the score and the rule ids are.
 */
@Service
public class DetectionEngine {

    /** Longest snippet echoed back in a match, so responses cannot become a copy of a huge prompt. */
    static final int MAX_SNIPPET_LENGTH = 200;

    private static final Logger log = LoggerFactory.getLogger(DetectionEngine.class);

    private final List<DetectionRule> rules;
    private final PromptNormalizer normalizer;
    private final RiskScorer scorer;

    public DetectionEngine(
            List<DetectionRule> allRules,
            PromptNormalizer normalizer,
            RiskScorer scorer,
            PromptGuardProperties properties) {
        Set<String> disabled = new HashSet<>(properties.disabledRules());
        Set<String> seen = new HashSet<>();
        for (DetectionRule rule : allRules) {
            if (!seen.add(rule.id())) {
                throw new IllegalStateException("Duplicate detection rule id: " + rule.id());
            }
        }
        this.rules = allRules.stream()
                .filter(rule -> !disabled.contains(rule.id()))
                .sorted(Comparator.comparing(DetectionRule::id))
                .toList();
        this.normalizer = normalizer;
        this.scorer = scorer;
    }

    public AnalysisResult analyze(String prompt) {
        long startNanos = System.nanoTime();
        NormalizedPrompt normalized = normalizer.normalize(prompt);

        List<RuleMatch> matches = new ArrayList<>();
        for (DetectionRule rule : rules) {
            rule.evaluate(normalized.text()).map(match -> toOriginalSpan(match, normalized)).ifPresent(matches::add);
        }
        matches.sort(Comparator.comparingInt(RuleMatch::start).thenComparing(RuleMatch::ruleId));

        int score = scorer.score(matches);
        Severity severity = scorer.severity(score);
        boolean blocked = scorer.isBlocked(score);
        List<Category> categories = RiskScorer.categories(matches);
        long elapsedMs = (System.nanoTime() - startNanos) / 1_000_000;

        log.info("analysis complete promptLength={} score={} blocked={} ruleIds={}",
                prompt.length(), score, blocked, matches.stream().map(RuleMatch::ruleId).toList());

        return new AnalysisResult(score, severity, blocked, categories, List.copyOf(matches), Instant.now(), elapsedMs);
    }

    /** The active rules, ordered by id. */
    public List<DetectionRule> rules() {
        return rules;
    }

    private static RuleMatch toOriginalSpan(RuleMatch match, NormalizedPrompt normalized) {
        int start = normalized.originalStart(match.start());
        int end = normalized.originalEnd(match.end());
        String snippet = normalized.original().substring(start, end);
        if (snippet.length() > MAX_SNIPPET_LENGTH) {
            snippet = snippet.substring(0, MAX_SNIPPET_LENGTH);
        }
        return match.withSpan(snippet, start, end);
    }
}
