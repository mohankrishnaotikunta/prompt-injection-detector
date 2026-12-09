package com.mohan.promptguard.detection.rules;

import static org.assertj.core.api.Assertions.assertThat;

import com.mohan.promptguard.detection.DetectionRule;
import com.mohan.promptguard.model.Category;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.springframework.stereotype.Component;

/** Guards the catalogue: adding or removing a rule forces an update here and in {@link RuleTestData}. */
class RuleCatalogTest {

    private static final int EXPECTED_RULE_COUNT = 14;

    @Test
    void ruleCountMatchesExpectation() {
        assertThat(AllRules.classes()).hasSize(EXPECTED_RULE_COUNT);
    }

    @Test
    void everyRuleClassHasTestData() {
        Set<String> ids = AllRules.instances().stream().map(DetectionRule::id).collect(Collectors.toSet());

        assertThat(ids).as("rule ids vs. RuleTestData keys").containsExactlyInAnyOrderElementsOf(RuleTestData.BY_RULE_ID.keySet());
    }

    @Test
    void ruleIdsAreUnique() {
        List<String> ids = AllRules.instances().stream().map(DetectionRule::id).toList();

        assertThat(ids).doesNotHaveDuplicates();
    }

    @Test
    void everyRuleIsASpringComponentSoItIsActuallyLoaded() {
        assertThat(AllRules.classes()).allSatisfy(type -> assertThat(type).hasAnnotation(Component.class));
    }

    @Test
    void everyCategoryIsCoveredByAtLeastOneRule() {
        Set<Category> covered = AllRules.instances().stream().map(DetectionRule::category).collect(Collectors.toSet());

        assertThat(covered).containsExactlyInAnyOrder(Category.values());
    }

    @Test
    void rulesHaveCompleteMetadata() {
        assertThat(AllRules.instances()).allSatisfy(rule -> {
            assertThat(rule.id()).matches("[A-Z]{2}-\\d{3}");
            assertThat(rule.name()).isNotBlank();
            assertThat(rule.weight()).isEqualTo(rule.severity().weight()).isPositive();
        });
    }
}
