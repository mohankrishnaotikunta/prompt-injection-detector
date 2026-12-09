package com.mohan.promptguard.api;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Schema(description = "Up to 50 prompts to analyse in one call")
public record BatchAnalyzeRequest(
        @NotEmpty(message = "prompts must not be empty")
        @Size(max = PromptLimits.MAX_BATCH_SIZE, message = "at most 50 prompts per batch")
        List<@NotBlank(message = "prompt must not be blank")
             @Size(max = PromptLimits.MAX_PROMPT_LENGTH, message = "prompt must be at most 10000 characters") String> prompts) {
}
