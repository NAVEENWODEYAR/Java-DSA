package com.dsa.iterations;

/**
 * Demonstrates different ways to find the largest number.
 */
public class LargestAmongNumbers {

    /**
     * Finds and prints the largest among three numbers.
     *
     * @param a first number
     * @param b second number
     * @param c third number
     */
    static void maxOfNnumbers(
    		int a, 
    		int b, 
    		int c) {

        // Check if a is the largest.
        if (a > b && a > c) {
            System.out.println(a + " is greater than " + b + " and " + c);
        }

        // Check if b is the largest.
        else if (b > a && b > c) {
            System.out.println(b + " is greater than " + a + " and " + c);

        }

        // Otherwise, c is the largest.
        else {
            System.out.println(c + " is greater than " + a + " and " + b);
        }
    }

    public static void main(String[] args) {

        // Find the largest among three numbers.
        System.out.println("**** Largest Numbers ****");
        int a = 5, b = 4;
        

        // Find the largest using Math.max().
        maxOfNnumbers(1, 2, 3);
        System.out.println(Math.max(a, b));

        // Find the largest using the ternary operator.
        System.out.println(a > b ? a : b);
    }
}