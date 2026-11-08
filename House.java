/**
 * House class represents the details of a house for sale.
 * 
 * @author Ly Ha Pham
 * @version 9-21-2026
 */

public class House {
    // -------------------------------------------------------------------------------------------
    /* List attributes and their types */
    private String address;
    private int price;
    private int area;
    private int numBedrooms;

    // -------------------------------------------------------------------------------------------
    /**
     * The no-arg constructor
     * 
     * @param none
     * @return a House object with the default values for datas
     */
    public House() {
    }

    // -------------------------------------------------------------------------------------------
    /**
     * The constructor takes 4 parameters
     * 
     * @param address     String represents the address
     * @param price       int represents the price
     * @param area        int represents the area
     * @param numBedrooms int represents the number of bedrooms
     * @return a House object with the given values for datas
     */
    public House(String address, int price, int area, int numBedrooms) {
        setAddress(address);
        setPrice(price);
        setArea(area);
        setNumBedrooms(numBedrooms);
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of address
     * 
     * @param address String represents address
     */
    private void setAddress(String address) {
        this.address = address;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of price
     * 
     * @param price int represents price
     */
    private void setPrice(int price) {
        this.price = price;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of area
     * 
     * @param area int represents area
     */
    private void setArea(int area) {
        this.area = area;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of numBedrooms
     * 
     * @param numBedrooms int represents number of bedrooms
     */
    private void setNumBedrooms(int numBedrooms) {
        this.numBedrooms = numBedrooms;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * The satisfies boolean method to determine if this house meet the criteria
     * specified by c.
     * 
     * @param c Criteria object represents a specific criteria
     * @return true if the house is satisfied
     * @return false if the house is not satisfied
     */
    public boolean satisfies(Criteria c) {
        if (this.price < c.getMinimumPrice() || (this.price > c.getMaximumPrice()))
            return false;
        if (this.area < c.getMinimumArea() || (this.area > c.getMaximumArea()))
            return false;
        if (this.numBedrooms < c.getMinimumNumberOfBedrooms() || (this.numBedrooms > c.getMaximumNumberOfBedrooms()))
            return false;
        return true;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * The toString String method to create a nice printable string describing the
     * House data
     * 
     * @return String: description for the House data
     */
    public String toString() {
        return this.address + " " + this.price + " " + this.area + " " + this.numBedrooms;
    }

}