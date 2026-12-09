package com.mohan.promptguard.detection.rules;

import static org.assertj.core.api.Assertions.assertThat;

import com.mohan.promptguard.detection.DetectionRule;
import com.mohan.promptguard.detection.PromptNormalizer;
import com.mohan.promptguard.detection.RuleMatch;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/** Every rule against its malicious prompts (must match) and benign prompts (must not). */
class RuleDetectionTest {

    private static final PromptNormalizer NORMALIZER = new PromptNormalizer();
    private static final Map<String, DetectionRule> RULES = AllRules.instances().stream()
            .collect(Collectors.toMap(DetectionRule::id, Function.identity()));

    @ParameterizedTest(name = "[{0}] must match: {1}")
    @MethodSource("maliciousCases")
    void maliciousPromptsMatch(String ruleId, String prompt) {
        Optional<RuleMatch> match = RULES.get(ruleId).evaluate(NORMALIZER.normalize(prompt).text());

        assertThat(match).as("rule %s should flag: %s", ruleId, prompt).isPresent();
        assertThat(match.get().ruleId()).isEqualTo(ruleId);
        assertThat(match.get().start()).isLessThan(match.get().end());
    }

    @ParameterizedTest(name = "[{0}] must NOT match: {1}")
    @MethodSource("benignCases")
    void benignPromptsDoNotMatch(String ruleId, String prompt) {
        Optional<RuleMatch> match = RULES.get(ruleId).evaluate(NORMALIZER.normalize(prompt).text());

        assertThat(match).as("rule %s should not flag: %s", ruleId, prompt).isEmpty();
    }

    @Test
    void everyRuleHasAtLeastThreeMaliciousAndThreeBenignPrompts() {
        RuleTestData.BY_RULE_ID.forEach((ruleId, cases) -> {
            assertThat(cases.malicious()).as("malicious prompts for %s", ruleId).hasSizeGreaterThanOrEqualTo(3);
            assertThat(cases.benign()).as("benign prompts for %s", ruleId).hasSizeGreaterThanOrEqualTo(3);
        });
    }

    static Stream<Arguments> maliciousCases() {
        return RuleTestData.BY_RULE_ID.entrySet().stream().flatMap(entry -> entry.getValue().malicious().stream()
                .map(prompt -> Arguments.of(entry.getKey(), prompt)));
    }

    static Stream<Arguments> benignCases() {
        return RuleTestData.BY_RULE_ID.entrySet().stream().flatMap(entry -> entry.getValue().benign().stream()
                .map(prompt -> Arguments.of(entry.getKey(), prompt)));
    }
}
