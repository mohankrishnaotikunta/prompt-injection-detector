package com.mohan.promptguard;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mohan.promptguard.detection.DetectionEngine;
import com.mohan.promptguard.detection.RuleMatch;
import com.mohan.promptguard.model.AnalysisResult;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/** Keeps the files in samples/ honest: README readers who try them must see what is documented. */
@SpringBootTest
class SamplesTest {

    private static final ObjectMapper JSON = new ObjectMapper();

    @Autowired
    DetectionEngine engine;

    @Test
    void maliciousSamplesMatchTheirExpectedRulesAndBlockedFlag() throws IOException {
        for (JsonNode sample : read("samples/malicious.json")) {
            AnalysisResult result = engine.analyze(sample.get("prompt").asText());
            List<String> expected = new ArrayList<>();
            sample.get("expectedRules").forEach(rule -> expected.add(rule.asText()));

            assertThat(result.matches()).as(sample.get("description").asText())
                    .extracting(RuleMatch::ruleId).containsAll(expected);
            assertThat(result.blocked()).as("blocked: " + sample.get("description").asText())
                    .isEqualTo(sample.get("expectedBlocked").asBoolean());
        }
    }

    @Test
    void benignSamplesAreClean() throws IOException {
        for (JsonNode sample : read("samples/benign.json")) {
            AnalysisResult result = engine.analyze(sample.get("prompt").asText());

            assertThat(result.matches()).as(sample.get("description").asText()).isEmpty();
        }
    }

    @Test
    void batchRequestSampleIsWithinTheApiLimits() throws IOException {
        assertThat(read("samples/batch-request.json").get("prompts")).hasSizeBetween(1, 50);
    }

    private static JsonNode read(String path) throws IOException {
        return JSON.readTree(Files.readString(Path.of(path)));
    }
}
