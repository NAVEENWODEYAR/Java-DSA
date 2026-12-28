package com.dsa.iterations;

import java.util.Scanner;

/**
 * Demonstrates the use of nested switch statements.
 *
 * The outer switch checks the college year.
 * The inner switch checks the branch.
 */
public class NestedSwitchCase {

    public static void main(String[] args) {

        // Create Scanner to read user input.
        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("        STUDENT SUBJECT INFORMATION       ");
        System.out.println("==========================================");

        // Read branch (C = Computer, E = Electronics, M = Mechanical).
        System.out.print("Enter your branch (C/E/M): ");
        char branch = sc.next().toUpperCase().charAt(0);

        // Read college year (1 to 4).
        System.out.print("Enter your college year (1-4): ");
        int collegeYear = sc.nextInt();

        System.out.println();
        System.out.println("Branch       : " + branch);
        System.out.println("College Year : " + collegeYear);

        System.out.println();
        System.out.println("Subjects:");
        System.out.println("------------------------------------------");

        // Outer switch checks the college year.
        switch (collegeYear) {

            // First-year subjects are common to all branches.
            case 1:
                System.out.println("English");
                System.out.println("Mathematics");
                System.out.println("Science");
                break;

            // Second-year subjects depend on the branch.
            case 2:

                // Inner switch checks the branch.
                switch (branch) {

                    case 'C':
                        System.out.println("Operating System");
                        System.out.println("Java");
                        System.out.println("Data Structure");
                        break;

                    case 'E':
                        System.out.println("Microprocessors");
                        System.out.println("Logic Switching Theory");
                        break;

                    case 'M':
                        System.out.println("Drawing");
                        System.out.println("Manufacturing Machines");
                        break;

                    default:
                        System.out.println("Invalid branch!");
                }
                break;

            // Third-year subjects depend on the branch.
            case 3:

                switch (branch) {

                    case 'C':
                        System.out.println("Computer Organization");
                        System.out.println("Multimedia");
                        break;

                    case 'E':
                        System.out.println("Fundamentals of Logic Design");
                        System.out.println("Microelectronics");
                        break;

                    case 'M':
                        System.out.println("Internal Combustion Engines");
                        System.out.println("Mechanical Vibration");
                        break;

                    default:
                        System.out.println("Invalid branch!");
                }
                break;

            // Fourth-year subjects depend on the branch.
            case 4:

                switch (branch) {

                    case 'C':
                        System.out.println("Data Communication and Networks");
                        System.out.println("Multimedia");
                        break;

                    case 'E':
                        System.out.println("Embedded System");
                        System.out.println("Image Processing");
                        break;

                    case 'M':
                        System.out.println("Production Technology");
                        System.out.println("Thermal Engineering");
                        break;

                    default:
                        System.out.println("Invalid branch!");
                }
                break;

            // Handle invalid college year.
            default:
                System.out.println("Invalid college year! Enter 1 to 4.");
        }

        System.out.println("==========================================");
        System.out.println("              PROGRAM ENDED               ");
        System.out.println("==========================================");

        // Close Scanner.
        sc.close();
    }
}