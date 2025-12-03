/**
 * Java program to find and print numbers dividable by 3 without rest (%).
 */

package com.numbers;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating a list of 27 random numbers
        List<Integer> list = new ArrayList<>();

        // Creating loop to fill the list
        for (int index = 0; index < 27; index++) {

            // Adding numbers to the list
            list.add(new Random().nextInt());

        }

        // Checking if numbers are dividable by 3 and printing the result to console
        for (int index = 0; index < 27; index++) {

            // Helping variable
            int tmp = list.get(index);

            // Condition
            if (tmp % 3 == 0) {

                // Printing to console
                System.out.println(tmp + " is dividable by 3.");
            }
        }
    }
}