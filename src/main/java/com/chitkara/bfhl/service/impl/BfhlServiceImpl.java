package com.chitkara.bfhl.service.impl;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;
import com.chitkara.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of {@link BfhlService}.
 *
 * <p>Classification rules (per element in the input array):
 * <ul>
 *   <li>A string whose every character is a digit → number (odd/even based on numeric value)</li>
 *   <li>A string whose every character is a letter (A-Z / a-z) → alphabet (returned UPPERCASE)</li>
 *   <li>Anything else → special character</li>
 * </ul>
 *
 * <p>concat_string logic:
 * <ol>
 *   <li>Collect all alphabetic characters from <em>all</em> alphabetic elements, in input order.</li>
 *   <li>Reverse that sequence of characters.</li>
 *   <li>Apply alternating-caps starting with UPPER for the first character.</li>
 * </ol>
 */
@Service
public class BfhlServiceImpl implements BfhlService {

    // ── Personal details – update to your own ─────────────────────────────────
    private static final String USER_ID     = "tanish_singh_28082005";
    private static final String EMAIL       = "tanishsingh03@gmail.com";
    private static final String ROLL_NUMBER = "2310991908";
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public BfhlResponse process(BfhlRequest request) {

        List<String> data = request.getData();

        List<String> oddNumbers       = new ArrayList<>();
        List<String> evenNumbers      = new ArrayList<>();
        List<String> alphabets        = new ArrayList<>();
        List<String> specialChars     = new ArrayList<>();
        long         numericSum       = 0;

        // Characters collected from alphabetic elements (in input order, flattened)
        StringBuilder allAlphaChars = new StringBuilder();

        for (String element : data) {

            if (isNumber(element)) {
                // Classify as odd or even
                long value = Long.parseLong(element);
                numericSum += value;
                if (value % 2 == 0) {
                    evenNumbers.add(element);
                } else {
                    oddNumbers.add(element);
                }

            } else if (isAlphabet(element)) {
                // Uppercase the entire element and add to alphabets list
                alphabets.add(element.toUpperCase());
                // Collect individual characters for concat_string computation
                allAlphaChars.append(element);

            } else {
                // Neither pure number nor pure alphabet → special character
                specialChars.add(element);
            }
        }

        // Build concat_string
        String concatString = buildConcatString(allAlphaChars.toString());

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialChars)
                .sum(String.valueOf(numericSum))
                .concatString(concatString)
                .build();
    }

    // ── Helper methods ─────────────────────────────────────────────────────────

    /**
     * Returns {@code true} if every character in {@code s} is an ASCII digit.
     * Empty strings are NOT considered numbers.
     */
    private boolean isNumber(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    /**
     * Returns {@code true} if every character in {@code s} is an ASCII letter.
     * Empty strings are NOT considered alphabets.
     */
    private boolean isAlphabet(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    /**
     * Builds the concat_string from the collected alphabetical characters.
     *
     * <ol>
     *   <li>Reverse the full sequence of alphabetic characters.</li>
     *   <li>Apply alternating caps: index 0 → UPPER, index 1 → lower, index 2 → UPPER, …</li>
     * </ol>
     *
     * @param allAlpha all alphabetic characters concatenated in input order
     * @return the alternating-caps reversed string
     */
    private String buildConcatString(String allAlpha) {
        if (allAlpha.isEmpty()) return "";

        // Reverse the character sequence
        String reversed = new StringBuilder(allAlpha).reverse().toString();

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            // Even index → UPPER, Odd index → lower
            result.append(i % 2 == 0
                    ? Character.toUpperCase(c)
                    : Character.toLowerCase(c));
        }
        return result.toString();
    }
}
