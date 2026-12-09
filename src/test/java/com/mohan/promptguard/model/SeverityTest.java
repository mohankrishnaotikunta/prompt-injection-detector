package com.mohan.promptguard.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SeverityTest {

    @ParameterizedTest(name = "score {0} -> {1}")
    @CsvSource({
            "0,NONE", "1,LOW", "24,LOW", "25,MEDIUM", "49,MEDIUM",
            "50,HIGH", "79,HIGH", "80,CRITICAL", "100,CRITICAL"})
    void scoreBands(int score, Severity expected) {
        assertThat(Severity.fromScore(score)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({"NONE,0", "LOW,10", "MEDIUM,25", "HIGH,45", "CRITICAL,70"})
    void weights(Severity severity, int weight) {
        assertThat(severity.weight()).isEqualTo(weight);
    }
}
