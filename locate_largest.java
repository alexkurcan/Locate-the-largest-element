/*
 * Name: Locate Largest Element
 * Purpose: Should be able to find the largest element in a 2D array and return its location
 * Programmer: Alex Kurcan
 * Date: 09/30/2025
 */

import java.util.Scanner;

public class locate_largest {

    // Method that finds the largest element and returns its location
    public static int[] locateLargest(double[][] a) {
        // make an array to hold row and column of the largest number
        int[] location = new int[2];

        // start by assuming the first element is the largest
        double max = a[0][0];
        location[0] = 0; // row
        location[1] = 0; // column

        // check every element in the array
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] > max) {
                    max = a[i][j];
                    location[0] = i; // save the row number
                    location[1] = j; // save the column number
                }
            }
        }

        // return the location
        return location;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // ask user for number of rows
        System.out.print("How many rows does your array have? ");
        int rows = input.nextInt();

        // ask user for number of columns
        System.out.print("How many columns does your array have? ");
        int cols = input.nextInt();

        // make the array
        double[][] array = new double[rows][cols];

        // fill the array with numbers from the user
        System.out.println("Now enter the numbers for the array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Enter value for row " + i + " and column " + j + ": ");
                array[i][j] = input.nextDouble();
            }
        }

        // find the largest element using the method
        int[] largestLocation = locateLargest(array);

        // show the result
        System.out.println("The location of the largest element is at ("
                           + largestLocation[0] + ", "
                           + largestLocation[1] + ")");
    }
}
