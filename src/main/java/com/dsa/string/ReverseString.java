package com.dsa.string;


/**
 * Reverses a string using a loop.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class ReverseString {

    /**
     * Reverses the given string.
     *
     * @param str the input string
     */
    static void reverse(String str) {

        // Traverse the string from the last character.
        for (int i = str.length() - 1; i >= 0; i--) {
            System.out.print(str.charAt(i));
        }
    }

    public static void main(String[] args) {

        String str = "hello";

        System.out.println("Original String: " + str);

        System.out.print("Reversed String: ");
        reverse(str);
    }
}
