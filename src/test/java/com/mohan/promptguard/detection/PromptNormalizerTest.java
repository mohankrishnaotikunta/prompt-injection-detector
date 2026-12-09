package com.mohan.promptguard.detection;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PromptNormalizerTest {

    private final PromptNormalizer normalizer = new PromptNormalizer();

    private String norm(String s) {
        return normalizer.normalize(s).text();
    }

    @Test
    void lowercases() {
        assertThat(norm("IgNoRe ALL")).isEqualTo("ignore all");
    }

    @Test
    void collapsesWhitespaceAndTrims() {
        assertThat(norm("  ignore \t\n  all \r\n instructions  ")).isEqualTo("ignore all instructions");
    }

    @Test
    void stripsZeroWidthCharacters() {
        assertThat(norm("ig​no‌re‍ ﻿all")).isEqualTo("ignore all");
    }

    @Test
    void appliesNfkcSoFullWidthAndLigaturesFold() {
        assertThat(norm("ｉｇｎｏｒｅ")).isEqualTo("ignore"); // full-width letters
        assertThat(norm("ﬁle")).isEqualTo("file"); // fi ligature
    }

    @Test
    void straightensTypographicQuotes() {
        assertThat(norm("you’re now")).isEqualTo("you're now");
    }

    @Test
    void emptyAndBlankInputsNormalizeToEmpty() {
        assertThat(norm("")).isEmpty();
        assertThat(norm("   \n\t ")).isEmpty();
    }

    @Test
    void mapsNormalizedOffsetsBackToTheOriginal() {
        String original = "  Hi   there,​ IGNORE   previous";
        NormalizedPrompt normalized = normalizer.normalize(original);
        int start = normalized.text().indexOf("ignore");
        int end = normalized.text().length();

        assertThat(original.substring(normalized.originalStart(start), normalized.originalEnd(end)))
                .isEqualTo("IGNORE   previous");
    }

    @Test
    void zeroWidthInsideAWordStillMapsToTheWholeOriginalSpan() {
        String original = "x ig​nore y";
        NormalizedPrompt normalized = normalizer.normalize(original);
        int start = normalized.text().indexOf("ignore");

        assertThat(original.substring(normalized.originalStart(start), normalized.originalEnd(start + 6)))
                .isEqualTo("ig​nore");
    }

    @Test
    void combiningMarksStayWithTheirBaseCharacter() {
        assertThat(norm("é")).isEqualTo("é"); // NFKC composes e + acute
    }

    @Test
    void handlesSupplementaryCharactersAndExpansionWithoutOverflow() {
        String original = "😀 " + "ﷺ".repeat(40); // emoji, then a character that expands to 18 chars
        NormalizedPrompt normalized = normalizer.normalize(original);

        assertThat(normalized.text().length()).isGreaterThan(original.length());
        assertThat(normalized.originalEnd(normalized.text().length())).isEqualTo(original.length());
    }
}
