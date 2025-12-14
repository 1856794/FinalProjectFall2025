
/**
 * Citizen class
 * two fields each with getters and setters
 * has no arg and arg constructors
 * toString modified to give more information
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 12/12/2025
 */
public class Citizen
{
    private String firstName;
    private String lastName;
    

    /**
     * Constructor for objects of class Citizen with no args
     */
    public Citizen()
    {
        firstName = "No name";
        lastName = "No name";
    }
    
    /**
     * constructor with args
     * 
     * @param inFirst the first name we want set
     * @param inLast the last name we want set
     */
    public Citizen(String inFirst, String inLast){
        firstName = inFirst;
        lastName = inLast;
    }

    /**
     * setter for the first name
     *
     * @param inFirst the name we want to set to
     */
    public void setFirstName(String inFirst)
    {
       firstName = inFirst; 
    }
    
    /**
     * getter for the first name
     * 
     * @return the string for first name
     */
    public String getFirstName(){
        return firstName;
    }
    
    /**
     * setter for last name
     * 
     * @param inLast the last name we want to set
     */
    public void setLastName(String inLast){
        lastName = inLast;
    }
    
    /**
     * getter for last name
     * 
     * @return string for last name
     */
    public String getLastName(){
        return lastName;
    }
    
    /**
     * toString with more relevant info
     * 
     * @return a string with the first and last name
     */
    public String toString(){
        return firstName + " " + lastName;
    }
}