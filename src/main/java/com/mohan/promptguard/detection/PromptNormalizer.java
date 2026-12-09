package com.mohan.promptguard.detection;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.Locale;
import org.springframework.stereotype.Component;

/**
 * Makes trivially obfuscated prompts comparable: Unicode NFKC, lower-case, zero-width characters
 * removed, whitespace runs collapsed to a single space, typographic quotes straightened.
 *
 * <p>Works one grapheme cluster (base character plus combining marks) at a time so that every
 * normalized character remembers which part of the original produced it.
 */
@Component
public class PromptNormalizer {

    public NormalizedPrompt normalize(String original) {
        int length = original.length();
        StringBuilder out = new StringBuilder(length);
        int[] starts = new int[Math.max(16, length)];
        int[] ends = new int[Math.max(16, length)];

        int i = 0;
        while (i < length) {
            int clusterStart = i;
            i += Character.charCount(original.codePointAt(i));
            while (i < length && isCombiningMark(original.codePointAt(i))) {
                i += Character.charCount(original.codePointAt(i));
            }
            String cluster = Normalizer.normalize(original.substring(clusterStart, i), Normalizer.Form.NFKC)
                    .toLowerCase(Locale.ROOT);

            for (int k = 0; k < cluster.length(); k++) {
                char c = cluster.charAt(k);
                if (isZeroWidth(c)) {
                    continue;
                }
                if (isSpace(c)) {
                    if (out.length() == 0) {
                        continue; // leading whitespace
                    }
                    if (out.charAt(out.length() - 1) == ' ') {
                        ends[out.length() - 1] = i; // extend the collapsed run
                        continue;
                    }
                    c = ' ';
                } else {
                    c = straightenQuote(c);
                }
                if (out.length() == starts.length) {
                    starts = Arrays.copyOf(starts, starts.length * 2);
                    ends = Arrays.copyOf(ends, ends.length * 2);
                }
                starts[out.length()] = clusterStart;
                ends[out.length()] = i;
                out.append(c);
            }
        }
        if (out.length() > 0 && out.charAt(out.length() - 1) == ' ') {
            out.setLength(out.length() - 1); // trailing whitespace
        }
        return new NormalizedPrompt(original, out.toString(), starts, ends);
    }

    private static boolean isCombiningMark(int codePoint) {
        int type = Character.getType(codePoint);
        return type == Character.NON_SPACING_MARK
                || type == Character.ENCLOSING_MARK
                || type == Character.COMBINING_SPACING_MARK;
    }

    private static boolean isZeroWidth(char c) {
        return (c >= '​' && c <= '‍') // zero-width space / non-joiner / joiner
                || c == '﻿' // byte order mark
                || c == '⁠' // word joiner
                || c == '­'; // soft hyphen
    }

    private static boolean isSpace(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    private static char straightenQuote(char c) {
        return switch (c) {
            case '‘', '’', 'ʼ' -> '\'';
            case '“', '”' -> '"';
            default -> c;
        };
    }
}
