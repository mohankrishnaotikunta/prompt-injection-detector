package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.detection.DetectionRule;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AssignableTypeFilter;

/** Test helper: finds every concrete {@link DetectionRule} on the classpath in the rules package. */
public final class AllRules {

    static final String RULES_PACKAGE = "com.mohan.promptguard.detection.rules";

    public static List<Class<?>> classes() {
        ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false);
        scanner.addIncludeFilter(new AssignableTypeFilter(DetectionRule.class));
        Set<BeanDefinition> found = scanner.findCandidateComponents(RULES_PACKAGE);
        return found.stream().map(AllRules::load).sorted(java.util.Comparator.comparing(Class::getName)).toList();
    }

    public static List<DetectionRule> instances() {
        return classes().stream().map(AllRules::instantiate).toList();
    }

    private static Class<?> load(BeanDefinition definition) {
        try {
            return Class.forName(definition.getBeanClassName());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    private static DetectionRule instantiate(Class<?> type) {
        try {
            return (DetectionRule) type.getDeclaredConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new IllegalStateException("Rule " + type.getName() + " needs a public no-arg constructor", e);
        }
    }

    private AllRules() {
    }
}
