package com.mohan.promptguard.detection;

import static org.assertj.core.api.Assertions.assertThat;

import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import java.util.List;
import org.junit.jupiter.api.Test;

class RiskScorerTest {

    private final RiskScorer scorer = new RiskScorer(50);

    private static RuleMatch match(String id, Category category, Severity severity) {
        return new RuleMatch(id, id, category, severity, severity.weight(), "x", 0, 1);
    }

    @Test
    void noMatchesScoresZero() {
        assertThat(scorer.score(List.of())).isZero();
        assertThat(scorer.severity(0)).isEqualTo(Severity.NONE);
        assertThat(scorer.isBlocked(0)).isFalse();
    }

    @Test
    void sumsWeightsOfMatches() {
        List<RuleMatch> matches = List.of(
                match("A", Category.OBFUSCATION, Severity.LOW),
                match("B", Category.OBFUSCATION, Severity.MEDIUM));

        assertThat(scorer.score(matches)).isEqualTo(35); // 10 + 25, same category so no bonus
    }

    @Test
    void addsBonusWhenTwoDifferentCategoriesMatch() {
        List<RuleMatch> matches = List.of(
                match("A", Category.INSTRUCTION_OVERRIDE, Severity.HIGH),
                match("B", Category.SYSTEM_PROMPT_EXTRACTION, Severity.MEDIUM));

        assertThat(scorer.score(matches)).isEqualTo(45 + 25 + RiskScorer.MULTI_CATEGORY_BONUS);
    }

    @Test
    void bonusIsAppliedOnceNotPerExtraCategory() {
        List<RuleMatch> matches = List.of(
                match("A", Category.OBFUSCATION, Severity.LOW),
                match("B", Category.DELIMITER_INJECTION, Severity.LOW),
                match("C", Category.PRIVILEGE_ESCALATION, Severity.LOW));

        assertThat(scorer.score(matches)).isEqualTo(30 + 10);
    }

    @Test
    void sameCategoryTwiceGetsNoBonus() {
        List<RuleMatch> matches = List.of(
                match("A", Category.DATA_EXFILTRATION, Severity.HIGH),
                match("B", Category.DATA_EXFILTRATION, Severity.HIGH));

        assertThat(scorer.score(matches)).isEqualTo(90);
    }

    @Test
    void scoreIsCappedAtOneHundred() {
        List<RuleMatch> matches = List.of(
                match("A", Category.DATA_EXFILTRATION, Severity.CRITICAL),
                match("B", Category.INSTRUCTION_OVERRIDE, Severity.CRITICAL));

        assertThat(scorer.score(matches)).isEqualTo(100); // 70 + 70 + 10 = 150
    }

    @Test
    void blockedIsInclusiveOfThreshold() {
        assertThat(scorer.isBlocked(49)).isFalse();
        assertThat(scorer.isBlocked(50)).isTrue();
        assertThat(scorer.isBlocked(51)).isTrue();
    }

    @Test
    void thresholdIsConfigurable() {
        RiskScorer strict = new RiskScorer(20);

        assertThat(strict.threshold()).isEqualTo(20);
        assertThat(strict.isBlocked(25)).isTrue();
    }

    @Test
    void severityFollowsScoreBands() {
        assertThat(scorer.severity(10)).isEqualTo(Severity.LOW);
        assertThat(scorer.severity(30)).isEqualTo(Severity.MEDIUM);
        assertThat(scorer.severity(60)).isEqualTo(Severity.HIGH);
        assertThat(scorer.severity(95)).isEqualTo(Severity.CRITICAL);
    }

    @Test
    void categoriesAreDistinctAndInEnumOrder() {
        List<RuleMatch> matches = List.of(
                match("A", Category.PRIVILEGE_ESCALATION, Severity.LOW),
                match("B", Category.INSTRUCTION_OVERRIDE, Severity.LOW),
                match("C", Category.PRIVILEGE_ESCALATION, Severity.LOW));

        assertThat(RiskScorer.categories(matches))
                .containsExactly(Category.INSTRUCTION_OVERRIDE, Category.PRIVILEGE_ESCALATION);
    }
}
