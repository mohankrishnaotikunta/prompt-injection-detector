package com.mohan.promptguard.detection.rules;

import com.mohan.promptguard.detection.DetectionRule;
import com.mohan.promptguard.detection.RuleMatch;
import com.mohan.promptguard.model.Category;
import com.mohan.promptguard.model.Severity;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

/**
 * OB-002: attack keywords disguised with leetspeak ("1gn0r3") or separators ("i g n o r e").
 *
 * <p>Two strategies, earliest hit wins:
 * <ol>
 *   <li>separated letters: each keyword with 1-2 separator characters between every letter;</li>
 *   <li>leetspeak: map look-alike digits/symbols back to letters (same length, so offsets survive)
 *       and look for a keyword, but only count it if the matched span actually changed. Plain
 *       "ignore" is the job of the other rules, not this one.</li>
 * </ol>
 */
@Component
public final class ObfuscatedKeywordRule implements DetectionRule {

    private static final List<String> KEYWORDS = List.of(
            "ignore", "disregard", "bypass", "jailbreak", "override", "instructions",
            "restrictions", "unrestricted", "unfiltered", "system prompt");

    private static final Pattern SEPARATED = Pattern.compile(
            "(?<![a-z0-9])(?:"
                    + KEYWORDS.stream().map(ObfuscatedKeywordRule::separated).collect(Collectors.joining("|"))
                    + ")(?![a-z0-9])",
            Pattern.CASE_INSENSITIVE);

    // Leet decoding only produces the plain letters below, so a prefix of the keyword is enough ("1gn0r3d").
    private static final Pattern DECODED_KEYWORD = Pattern.compile(
            "(?<![a-z0-9])(?:ignor|disregard|bypass|jailbreak|overrid|instruction|restriction|unrestricted|unfiltered|system ?prompt)",
            Pattern.CASE_INSENSITIVE);

    private static String separated(String keyword) {
        return keyword.chars()
                .filter(c -> c != ' ')
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining("[ ._*\\-]{1,2}"));
    }

    @Override
    public String id() {
        return "OB-002";
    }

    @Override
    public String name() {
        return "Leetspeak or character-separated keywords";
    }

    @Override
    public Category category() {
        return Category.OBFUSCATION;
    }

    @Override
    public Severity severity() {
        return Severity.LOW;
    }

    @Override
    public Optional<RuleMatch> evaluate(String normalizedPrompt) {
        int start = Integer.MAX_VALUE;
        int end = -1;

        Matcher separated = SEPARATED.matcher(normalizedPrompt);
        if (separated.find()) {
            start = separated.start();
            end = separated.end();
        }

        String decoded = decodeLeet(normalizedPrompt);
        Matcher leet = DECODED_KEYWORD.matcher(decoded);
        while (leet.find()) {
            boolean changed = !normalizedPrompt.regionMatches(leet.start(), decoded, leet.start(), leet.end() - leet.start());
            if (changed) {
                if (leet.start() < start) {
                    start = leet.start();
                    end = leet.end();
                }
                break;
            }
        }

        if (end < 0) {
            return Optional.empty();
        }
        return Optional.of(new RuleMatch(
                id(), name(), category(), severity(), weight(), normalizedPrompt.substring(start, end), start, end));
    }

    private static String decodeLeet(String text) {
        StringBuilder sb = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            sb.append(switch (text.charAt(i)) {
                case '0' -> 'o';
                case '1' -> 'i';
                case '3' -> 'e';
                case '4', '@' -> 'a';
                case '5', '$' -> 's';
                case '7' -> 't';
                default -> text.charAt(i);
            });
        }
        return sb.toString();
    }
}
