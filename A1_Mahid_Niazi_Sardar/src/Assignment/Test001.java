package Assignment;

/**
 * 
 * @author Mahid Niazi Sardar
 * Student ID: 2226124
 * Date of Submission : 27/10/2023
 * Module: SWE5202 Data Structures and Algorithms
 *
 */


/**
 * Stage 1
 * Test001 method is use to create the Object to test the four classes and make an appointment.
 * Also create the shallowCopy of the appointment objects and test both the original and shallow appointment objects data.
*/
public class Test001 {
	
	/**
	 * 
	 * @param args
	 * Create some initial Appointment objects
	 * Perform shallow copying by creating new objects with references to the same Date, Time, and MeetingRoom objects
	 * 
	 */
public static void main(String[] args) {

// Create some initial Appointment objects
Appointment originalAppointment1 = new Appointment("Maddi", "Meeting for work requirements", new Date(10, 10, 2023), new Time(10, 30), new MeetingRoom("B0-12"));
Appointment originalAppointment2 = new Appointment("Rana", "Board Meeting", new Date(12, 3, 2023), new Time(14, 0), new MeetingRoom("A2-03"));

// Perform shallow copying by creating new objects with references to the same Date, Time, and MeetingRoom objects
Appointment shallowCopy1 = new Appointment(originalAppointment1.getName(), originalAppointment1.getPurpose(), originalAppointment1.getDate(), originalAppointment1.getTime(), originalAppointment1.getRoom());
Appointment shallowCopy2 = new Appointment(originalAppointment2.getName(), originalAppointment2.getPurpose(), originalAppointment2.getDate(), originalAppointment2.getTime(), originalAppointment2.getRoom());
System.identityHashCode(shallowCopy1);
System.identityHashCode(shallowCopy2);
/**
 *  Display original  appointment details
 */
System.out.println("\nOriginal Appointment 1:\n");
System.out.println(originalAppointment1);
int originalHash1 = originalAppointment1.hashCode();
System.out.println("Memory of Original Appointment 1: " + originalHash1);

System.out.println("\nOriginal Appointment 2:\n");
System.out.println(originalAppointment2);
int originalHash2 = originalAppointment2.hashCode();
System.out.println("Memory of Original Appointment 2: " + originalHash2);

/**
 *  Display shallow copied appointment details
*/
System.out.println("\nShallow Copied Appointment 1:\n");
System.out.println(shallowCopy1);
int shallowCopyHash1 = shallowCopy1.hashCode();
System.out.println("Memory of Original Appointment 1: " + shallowCopyHash1);



System.out.println("\nShallow Copied Appointment 2:\n");
System.out.println(shallowCopy2);
int shallowCopyHash2 = shallowCopy2.hashCode();
System.out.println("Memory of Original Appointment 2: " + shallowCopyHash2);



//Check if the original and shallow copy hash codes are different
if (originalHash1 == shallowCopyHash1) {
    System.out.println("Original Appointment 1 and Shallow Copy 1 share the same hash code.");
} else {
    System.out.println("Original Appointment 1 and Shallow Copy 1 have different hash codes.");
}

if (originalHash2 == shallowCopyHash2) {
    System.out.println("Original Appointment 2 and Shallow Copy 2 share the same hash code.");
} else {
    System.out.println("Original Appointment 2 and Shallow Copy 2 have different hash codes.");
}

}
}



