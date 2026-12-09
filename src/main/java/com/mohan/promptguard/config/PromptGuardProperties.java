package com.mohan.promptguard.config;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

/**
 * Settings under {@code promptguard.*} in application.yml.
 *
 * @param threshold     prompts scoring at or above this value are blocked
 * @param disabledRules rule ids to switch off
 */
@Validated
@ConfigurationProperties(prefix = "promptguard")
public record PromptGuardProperties(
        @DefaultValue("50") @Min(1) @Max(100) int threshold,
        @DefaultValue List<String> disabledRules) {
}
