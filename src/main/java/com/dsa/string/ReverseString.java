package com.dsa.string;

/**
 * Reverses a string using a loop.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n) for the returned string.
 */
public class ReverseString {

    /**
     * Reverses the given string.
     *
     * @param str the input string
     * @return reversed string
     */
    static String reverse(String str) {

        // Traverse the string from the last character.
        StringBuilder reversed = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed.append(str.charAt(i));
        }

        return reversed.toString();
    }

    
    public static void main(String[] args) {

        // LeetCode-style test cases
        String[][] testCases = {
            {"hello", "olleh"},
            {"world", "dlrow"},
            {"a", "a"},
            {"", ""},
            {"Java", "avaJ"},
            {"12345", "54321"},
            {"madam", "madam"},
            {"Hello World", "dlroW olleH"}
        };

        int passed = 0;
        int failed = 0;

        for (int i = 0; i < testCases.length; i++) {

            String input = testCases[i][0];
            String expected = testCases[i][1];

            String actual = reverse(input);

            if (expected.equals(actual)) {
                System.out.println("Test Case " + (i + 1) + ": PASS");
                passed++;
            } else {
                System.out.println("Test Case " + (i + 1) + ": FAIL");
                System.out.println("Input    : " + input);
                System.out.println("Expected : " + expected);
                System.out.println("Actual   : " + actual);
                failed++;
            }
        }

        System.out.println("\n========== TEST SUMMARY ==========");
        System.out.println("Total Tests : " + testCases.length);
        System.out.println("Passed      : " + passed);
        System.out.println("Failed      : " + failed);
    }
}