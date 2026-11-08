/**
 * Criteria class contains the criteria cpecified by the user to select houses.
 * 
 * @author Ly Ha Pham
 * @version 9-21-2026
 */

public class Criteria {
    // -------------------------------------------------------------------------------------------
    /* List attributes and their types */
    private int minimumPrice;
    private int maximumPrice;
    private int minimumArea;
    private int maximumArea;
    private int minimumNumberOfBedrooms;
    private int maximumNumberOfBedrooms;

    // -------------------------------------------------------------------------------------------
    /**
     * The no-arg constructor
     * 
     * @param none
     * @return a Criteria object with the default values for criterias
     */
    public Criteria() {
    }

    // -------------------------------------------------------------------------------------------
    /**
     * The constructor takes 6 parameters
     * 
     * @param minimumPrice            int represents the minimum price
     * @param maximumPrice            int represents the maximum price
     * @param minimumArea             int represents the minimum area
     * @param maximumArea             int represents the maximum area
     * @param minimumNumberOfBedrooms int represents the minimum number of bedrooms
     * @param maximumNumberOfBedrooms int represents the maximum number of bedrooms
     * @return a Criteria object with the given values for criterias
     */
    public Criteria(int minimumPrice, int maximumPrice, int minimumArea, int maximumArea, int minimumNumberOfBedrooms,
            int maximumNumberOfBedrooms) {
        setMinimumPrice(minimumPrice);
        setMaximumPrice(maximumPrice);
        setMinimumArea(minimumArea);
        setMaximumArea(maximumArea);
        setMinimumNumberOfBedrooms(minimumNumberOfBedrooms);
        setMaximumNumberOfBedrooms(maximumNumberOfBedrooms);
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A public getter method to get the value of minimumPrice
     * 
     * @param none
     * @return minimumPrice
     */
    public int getMinimumPrice() {
        return minimumPrice;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of minimumPrice
     * 
     * @param minimumPrice int represents minimum price
     */
    private void setMinimumPrice(int minimumPrice) {
        this.minimumPrice = minimumPrice;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A public getter method to get the value of maximumPrice
     * 
     * @param none
     * @return maximumPrice
     */
    public int getMaximumPrice() {
        return maximumPrice;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of maximumPrice
     * 
     * @param maximumPrice int represents maximum price
     */
    private void setMaximumPrice(int maximumPrice) {
        this.maximumPrice = maximumPrice;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A public getter method to get the value of minimumArea
     * 
     * @param none
     * @return minimumArea
     */
    public int getMinimumArea() {
        return minimumArea;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of minimumArea
     * 
     * @param minimumArea int represents minimum area
     */
    private void setMinimumArea(int minimumArea) {
        this.minimumArea = minimumArea;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A public getter method to get the value of maximumArea
     * 
     * @param none
     * @return maximumArea
     */
    public int getMaximumArea() {
        return maximumArea;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of maximumArea
     * 
     * @param maximumArea int represents maximum area
     */
    private void setMaximumArea(int maximumArea) {
        this.maximumArea = maximumArea;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A public getter method to get the value of minimumMinimumNumberOfBedrooms
     * 
     * @param none
     * @return minimumMinimumNumberOfBedrooms
     */
    public int getMinimumNumberOfBedrooms() {
        return minimumNumberOfBedrooms;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of minimumNumberOfBedrooms
     * 
     * @param minimumNumberOfBedrooms int represents minimum number of bedrooms
     */
    private void setMinimumNumberOfBedrooms(int minimumNumberOfBedrooms) {
        this.minimumNumberOfBedrooms = minimumNumberOfBedrooms;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A public getter method to get the value of maximumPrice
     * 
     * @param none
     * @return maximumPrice
     */
    public int getMaximumNumberOfBedrooms() {
        return maximumNumberOfBedrooms;
    }

    // -------------------------------------------------------------------------------------------
    /**
     * A private setter method to set the value of maximumNumberOfBedrooms
     * 
     * @param maximumNumberOfBedrooms int represents maximum number of bedrooms
     */
    private void setMaximumNumberOfBedrooms(int maximumNumberOfBedrooms) {
        this.maximumNumberOfBedrooms = maximumNumberOfBedrooms;
    }
}