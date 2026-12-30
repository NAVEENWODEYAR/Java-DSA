package com.dsa.string;

/**
 * Finds the first occurrence of a pattern
 * inside the given text.
 *
 * Algorithm: Naive Pattern Matching
 *
 * Time Complexity: O(n * m)
 * Space Complexity: O(1)
 */
public class StringPatternSearch {

    public static int findPattern(String text, String pattern) {

        int n = text.length();
        int m = pattern.length();

        // Empty pattern is considered to match at index zero.
        if (m == 0) {
            return 0;
        }

        for (int i = 0; i <= n - m; i++) {

            int j = 0;

            // Compare pattern characters with text characters.
            while (j < m &&
                    text.charAt(i + j) == pattern.charAt(j)) {

                j++;
            }

            // Entire pattern matched.
            if (j == m) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        System.out.println(
            findPattern("sadbutsad", "sad")
        );
    }
}
