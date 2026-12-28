package com.dsa.iterations;

/**
 * Demonstrates a do-while loop.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class DoWhileEx {

    /**
     * Prints numbers from 0 to n using a do-while loop.
     *
     * @param n the limit
     */
    static void doWhileEx(int n) {

        // Initialize the counter.
        int i = 0;

        // Executes at least once before checking the condition.
        do {

            System.out.print(i + " ");

            i++;

        } while (i <= n);
    }

    public static void main(String[] args) {

        System.out.println("*********");

        // Print numbers from 0 to 10.
        doWhileEx(10);

        System.out.println();

        /*
         * Time Complexity: O(n)
         * The loop runs n + 1 times.
         *
         * Space Complexity: O(1)
         * Only one variable (i) is used.
         */
    }
}