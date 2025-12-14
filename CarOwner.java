
/**
 * extends the Citizen class
 * has an arg and no arg constructor
 * has 3 fields, all of which have their own getters and setters
 * also overrides Citizen's toString
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 12/12/25
 */
public class CarOwner extends Citizen
{
    // instance variables - replace the example below with your own
    private String license;
    private int month;
    private int year;

    /**
     * default constructor, calls superclass constructor,
     * and sets other fields to defaults
     * 
     */
    public CarOwner()
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }
    
    /**
     * constructor that calls arg having constructor from the superclass
     * and sets the fields to the inputted values
     * 
     * @param inFirst first name
     * @param inLast last name
     * @param inLicense license
     * @param inMonth the month
     * @param inYear the year
     */
    public CarOwner(String inFirst, String inLast, String inLicense,
                    int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }

    
    /**
     * setter for the license field
     * 
     * @param inLicense the license value you want
     */
    public void setLicense(String inLicense){
        license = inLicense;
    }
    
    /**
     * getter for the license field
     * 
     * @return the license
     */
    public String getLicense(){
        return license;
    }
    
    /**
     * setter for the month field
     * 
     * @param inMonth the month you want to set
     */
    public void setMonth(int inMonth){
        month = inMonth;
    }
    
    /**
     * getter for the month field
     * 
     * @return the int for month
     */
    public int getMonth(){
        return month;
    }
    
    /**
     * setter for the year field
     * 
     * @param int for the year we want
     */
    public void setYear(int inYear){
        year = inYear;
    }
    
    /**
     * getter for the year
     * 
     * @return the year 
     */
    public int getYear(){
        return year;
    }
    
    /**
     * overrides superclass toString and prints more needed info
     * 
     * @return a string with information we want
     */
    public String toString(){
        return super.toString() + "\t" + license + "\t" + month + "/" + year;
    }
}