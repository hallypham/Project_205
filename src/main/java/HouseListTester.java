
/**
 * HouseListTester class tests the Criteria and HouseList class.
 * 
 * @author Ly Ha Pham
 * @version 9-21-2026
 */

import java.util.Scanner;

public class HouseListTester extends HouseList {
    // -------------------------------------------------------------------------------------------
    /** Main method */
    public static void main(String[] args) {
        // Declare the list for available houses
        HouseList availableHouses = new HouseList("houses.txt");
        // Declare an array c to store 7 different Criteria objects
        Criteria[] c = new Criteria[7];

        // Read in seven different Criteria objects with varying upper and lower
        // limits for price, area and number of bedrooms.
        System.out.println(
                "Enter the criterias following the order (minPrice, maxPrice, minArea, maxArea, minBed, maxBed):");
        for (int i = 0; i < 7; i++) {
            System.out.println("Criteria " + i + ": ");
            c[i] = askingCriteria();
        }

        // For each criteria, use printHouses to print a list of houses that satisfy the
        // criterion.
        for (int i = 0; i < 7; i++) {
            System.out.println("These are some satisfied houses for the criteria " + i + " :");
            availableHouses.printHouses(c[i]);
        }
    }

    // -------------------------------------------------------------------------------------------
    /**
     * The askingCriteria Criteria method to read the input from the user for the
     * specific criterias
     * 
     * @param none
     * @return Criteria: a new crieria objects with specific values
     */
    private static Criteria askingCriteria() {
        Scanner input = new Scanner(System.in); // input: (i.e.) 1000 500000 100 5000 0 10
        // Declare an array a for the min and max of price, area, and number of bedrooms
        int[] a = new int[6];
        for (int i = 0; i < 6; i++) {
            a[i] = input.nextInt();
        } // a[i] stores the min and max of price, area, and bed
        return new Criteria(a[0], a[1], a[2], a[3], a[4], a[5]);
    }

}