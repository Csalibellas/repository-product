
package com.chicdion.recursion;

import java.util.Scanner;

public class RecursionProductApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] nums = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < nums.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            nums[i] = input.nextInt();
        }

        int product = multiply(nums, 0);

        System.out.println("\nProduct of the 5 numbers is: " + product);

        input.close();
    }

    // Recursive multiplies all numbers starting at the given index
    public static int multiply(int[] nums, int index) {
        // base case: last number
        if (index == nums.length - 1) {
            return nums[index];
        }

        // recursive step
        return nums[index] * multiply(nums, index + 1);
    }
}