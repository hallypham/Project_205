package house;

/**
 * HouseList class creates a HouseList object which contains a list of available houses and allows
 * for rsearching of houses that satisfy criteria. 
 * 
 * @author Ly Ha Pham
 * @version 10-11-2026
 */

import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;

public class HouseList {
  // -------------------------------------------------------------------------------------------
  /* List attributes and their types */
  ArrayList<House> houseList = new ArrayList<House>();
  private Scanner input;

  // -------------------------------------------------------------------------------------------
  /**
   * The no-arg constructor
   * 
   * @param none
   * @return a HouseList object with the default values for datas
   */
  public HouseList() {
  }

  // -------------------------------------------------------------------------------------------
  /**
   * The constructor takes 1 parameter
   * 
   * @param fileName String represents the name of the input file
   * @return a HouseList object with created House objects being read from the
   *         file
   */
  public HouseList(String fileName) {
    try {
      input = new Scanner(new File(fileName)); // Read the file
      while (input.hasNext()) {
        // Add a new house objects with full inforation
        houseList.add(new House(input.next(), Integer.parseInt(input.next()),
            Integer.parseInt(input.next()),
            Integer.parseInt(input.next())));
      }
    } catch (FileNotFoundException ex) { // Handle the exception
      System.out.println("Error: FileNotFoundException!");
      System.exit(1);
    } finally {
      input.close();
    }
  }

  // -------------------------------------------------------------------------------------------
  /**
   * The printHouse void method to print all the houses that satisfy the criterion
   * ‘c’
   * 
   * @param c Criteria object represents a specific criteria
   */
  public void printHouses(Criteria c) {
    System.out.println(getHouses(c));
  }

  // -------------------------------------------------------------------------------------------
  /**
   * The getHouses String method to concat string of the details of all houses
   * that satisfy the criterion ‘c’
   * 
   * @param c Criteria object represents a specific criteria
   * @return String: concatenated string of the details of all houses that satisfy
   *         the criterion ‘c’
   */
  public String getHouses(Criteria c) {
    String toString = "";
    for (int i = 0; i < houseList.size(); i++) {
      if (houseList.get(i).satisfies(c)) {
        toString += houseList.get(i).toString() + "\n";
      }
    }
    return toString;
  }

  // -------------------------------------------------------------------------------------------
  /**
   * The getSatisfiedHouses ArrayList method to return a list of houses that satisfy
   * the criterion ‘c’
   * 
   * @param c Criteria object represents a specific criteria
   * @return ArrayList<House>: a list of houses that satisfy the criterion ‘c’
   */
  public ArrayList<House> getSatisfiedHouses(Criteria c) {
    ArrayList<House> satisfiedHouses = new ArrayList<>();
    for (int i = 0; i < houseList.size(); i++) {
      if (houseList.get(i).satisfies(c)) {
        satisfiedHouses.add(houseList.get(i));
      }
    }
    return satisfiedHouses;
  }

}
