package com.mohan.promptguard.detection;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import java.util.Collection;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;

/**
 * Turns rule matches into a 0-100 risk score. Pure and stateless apart from the threshold,
 * so it can be tested without any rules or Spring.
 *
 * <p>score = min(100, sum of matched weights + 10 when two or more distinct categories matched)
 */
public class RiskScorer {

    public static final int MAX_SCORE = 100;
    public static final int MULTI_CATEGORY_BONUS = 10;

    private final int threshold;

    public RiskScorer(int threshold) {
        this.threshold = threshold;
    }

    public int score(Collection<RuleMatch> matches) {
        int sum = matches.stream().mapToInt(RuleMatch::weight).sum();
        long distinctCategories = matches.stream().map(RuleMatch::category).distinct().count();
        if (distinctCategories >= 2) {
            sum += MULTI_CATEGORY_BONUS;
        }
        return Math.min(MAX_SCORE, sum);
    }

    public Severity severity(int score) {
        return Severity.fromScore(score);
    }

    public boolean isBlocked(int score) {
        return score >= threshold;
    }

    public int threshold() {
        return threshold;
    }

    /** Distinct categories in enum order, handy for responses. */
    public static List<Category> categories(Collection<RuleMatch> matches) {
        return List.copyOf(matches.stream().map(RuleMatch::category).collect(Collectors.toCollection(TreeSet::new)));
    }
}
