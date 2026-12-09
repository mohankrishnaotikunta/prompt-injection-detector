package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.detection.DetectionRule;
import com.mohan.promptguard.detection.RuleMatch;
import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A rule backed by one or more regular expressions.
 *
 * <p>Patterns are compiled once, when the rule is constructed (application startup), and are
 * case-insensitive. ReDoS discipline for every pattern in this package: no nested unbounded
 * quantifiers, and every gap between phrases is a bounded {@code {0,n}}. Input length is capped
 * at the API boundary as well.
 */
public abstract class RegexRule implements DetectionRule {

    private final String id;
    private final String name;
    private final Category category;
    private final Severity severity;
    private final List<Pattern> patterns;

    protected RegexRule(String id, String name, Category category, Severity severity, String... regexes) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.severity = severity;
        this.patterns = Arrays.stream(regexes)
                .map(regex -> Pattern.compile(regex, Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE))
                .toList();
    }

    @Override
    public String id() {
        return id;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public Category category() {
        return category;
    }

    @Override
    public Severity severity() {
        return severity;
    }

    @Override
    public Optional<RuleMatch> evaluate(String normalizedPrompt) {
        int bestStart = Integer.MAX_VALUE;
        int bestEnd = -1;
        for (Pattern pattern : patterns) {
            Matcher matcher = pattern.matcher(normalizedPrompt);
            if (matcher.find() && matcher.start() < bestStart) {
                bestStart = matcher.start();
                bestEnd = matcher.end();
            }
        }
        if (bestEnd < 0) {
            return Optional.empty();
        }
        return Optional.of(new RuleMatch(
                id, name, category, severity, weight(),
                normalizedPrompt.substring(bestStart, bestEnd), bestStart, bestEnd));
    }
}
