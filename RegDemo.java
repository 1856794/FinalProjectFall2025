
/**
 * Runner used to demonstrate RegistrationMethods and CarOwner classes
 * 
 *
 * @author Robert Padilla
 * @version v1.0
 * @since 12/13/2025
 */
public class RegDemo
{
    public static void main(String[] args) throws Exception {
        RegistrationMethods dmv = new RegistrationMethods();

        dmv.setFileNames();
        int size = dmv.getArraySize();

        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);

        dmv.printArrayToFile(ltState, "List of Car Owners");

        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile(overdue, "Owners with Expired Registration");
        
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);

        dmv.printArrayToFile(almostDue,
            "Owners with registration expiring in three months or less"
        );

        System.out.println("Output written to: " + dmv.getOutputFileName());
    }
}