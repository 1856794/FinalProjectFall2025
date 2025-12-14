import java.util.*;
import java.io.*;
/**
 * class with lots of methods which are used to categorize car owners
 * into overdue and almost due
 * gets file name and output file name as well as path from the user
 * using scanners
 * separates information in the given csv file into information that
 * can be used to make CarOwner objects
 * Using the month and year given, calculates whether or not owners
 * are overdue or almost due, and prints that information out to a file
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 12/13/2025
 */
public class RegistrationMethods
{
    // instance variables - replace the example below with your own
    private String inputFileName;
    private String outputFileName;
    private static final int REG_MONTH = 4;
    private static final int REG_YEAR = 2025;
    
    /**
     * creates scanner and file object, gets user input for file name,
     * makes sure that file exists, then also gets the path of the
     * output file you want to make
     * 
     */
    public void setFileNames() throws IOException {
        Scanner keyboard = new Scanner(System.in);
        File f;

        do {
            System.out.print("Enter path for registration.csv: ");
            inputFileName = keyboard.nextLine();
            f = new File(inputFileName);
        } while (!f.exists());

        System.out.print("Enter path for output.txt: ");
        outputFileName = keyboard.nextLine();
    }
    
    /**
     * returns an int that counts the size of the array by the number
     * of lines
     * 
     * @return returns the number of lines
     */
    public int getArraySize() throws IOException {
        int count = 0;
        Scanner input = new Scanner(new File(inputFileName));
        input.nextLine();

        while (input.hasNextLine()) {
            count++;
            input.nextLine();
        }

        input.close();
        return count;
    }
    
    /**
     * creates a file object and a scanner of that object
     * uses try catch even though i think throws ioexception would work, 
     * but the instructions say to
     * separates info from the file in vars which are used to
     * make a CarOwner object, which are added to inArray
     * 
     * @param inArray array of CarOwner objects that we add to
     */
    public void processTextToArray(CarOwner[] inArray)  {
        int element = 0;

        try {
            File file = new File(inputFileName);
            Scanner input = new Scanner(file);

            input.nextLine();

            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] tokens = line.split(",");

                String last = tokens[0];
                String first = tokens[1];
                String license = tokens[2];
                int month = Integer.parseInt(tokens[3]);
                int year = Integer.parseInt(tokens[4]);

                inArray[element] =
                        new CarOwner(first, last, license, month, year);
                element++;
            }

            input.close();
        }
        catch (IOException e) {//instructions say to do this for some reason
            System.out.println("Didn't work?");
        }
    }
    
    /**
     * prints out the message we want to say as well as the info
     * from each object in the array. Printed null before, so 
     * now makes sure there no null
     * 
     * @param inArray array of CarOwner that we are reading
     * @param inMsg string for the message we want to print
     */
    public void printArrayToFile(CarOwner[] inArray, String inMsg) throws IOException {
        PrintWriter out = new PrintWriter(new FileWriter(outputFileName, true));

        out.println(inMsg);
        out.println("---------------------------------");

        for (CarOwner c : inArray) {
            if(c != null){
            out.println(c);
        }
        }

        out.println();
        out.close();
    }
    
    /**
     * flags overdue owners
     * 
     * 
     * @param inArray array of CarOwner to be used
     * @return returns a CarOwner object
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray) {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;
        int count = 0;

        for (int i = 0; i < inArray.length; i++) {
            int regMonths =
                inArray[i].getYear() * 12 + inArray[i].getMonth();

            if (monthsTotal - regMonths > 12) {
                count++;
            }
        }

        CarOwner[] overdue = new CarOwner[count];
        int index = 0;

        for (int i = 0; i < inArray.length; i++) {
            int regMonths =
                inArray[i].getYear() * 12 + inArray[i].getMonth();

            if (monthsTotal - regMonths > 12) {
                overdue[index++] = inArray[i];
            }
        }

        return overdue;
    }

    /**
     * flags owners that are close to being due
     * 
     * @param inArray array of CarOwner objects to be used
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray) {
        int count = 0;

        for (CarOwner c : inArray) {
            int monthsOld = (REG_YEAR - c.getYear()) * 12 + (REG_MONTH - c.getMonth());
            if (monthsOld >= 9 && monthsOld <= 12) {
                count++;
            }
        }

        CarOwner[] almostDue = new CarOwner[count];
        int i = 0;

        for (CarOwner c : inArray) {
            int monthsOld = (REG_YEAR - c.getYear()) * 12 + (REG_MONTH - c.getMonth());
            if (monthsOld > 9 && monthsOld <= 12) {
                almostDue[i++] = c;
            }
        }

        return almostDue;
    }

    /**
     * getter for the output file name
     * 
     * @return the output file name
     */
    public String getOutputFileName() {
        return outputFileName;
    }
    
}