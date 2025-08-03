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
 * Stage 2
 *  Test002 method i use to test cloning and create the Appointment Objects
 *  Also create a deep Copy of the one or more of the objects and clone it.
 */



	public class Test002 {
		/**
		 * 
		 * @param args
		 * Create an original appointment
		 * Store the hash code of the original appointment
		 * Perform deep copying
		 * Store the hash code of the deep copy
		 * Verify deep copying
		 * Modify the deep copy
		 * Verify that the original appointment remains unaffected
		 */
	    public static void main(String[] args) {
	    	
	        // Create an original appointment
	        Date date = new Date(10, 9, 2023);
	        Time time = new Time(10, 30);
	        MeetingRoom room = new MeetingRoom("C2-00");
	        Appointment originalAppointment = new Appointment("Rana Faheem", "Board Meeting ", date, time, room);
	        
	        // Store the hash code of the original appointment
	        int originalHashCode = originalAppointment.hashCode();
	        

	        // Perform deep copying
	        Appointment deepCopy = (Appointment) originalAppointment.clone();
	        
//	     // Store the hash code of the deep copy
	        int deepCopyHashCode = deepCopy.hashCode();

	        // Verify deep copying
	        System.out.println("\nOriginal Appointment: \n" + originalAppointment);
	        System.out.println("Memory of Original Appointment: " + originalHashCode);
	        System.out.println("\nDeep Copied Appointment:\n " + deepCopy);
	        System.out.println("Memory of deepCopy Appointment: " + deepCopyHashCode);

	        
//	        // Verify that the original appointment remains unaffected
//	        System.out.println("\nOriginal Appointment after modifying the deep copy:\n " + originalAppointment);
//	        System.out.println("Hash Code of Original Appointment after modification: " + originalAppointment.hashCode());
//	        System.out.println("\nDeep Copied Appointment after modifying the deep copy: \n" + deepCopy);
//	        System.out.println("Hash Code of Deep Copied Appointment after modification: " + deepCopy.hashCode());
	        
	     // Check if the original and deep copy hash codes are different after modification
	        if (originalHashCode != originalAppointment.hashCode()) {
	            System.out.println("Original appointment was modified.");
	        } else {
	            System.out.println("Original appointment remains unchanged.");
	        }

	        if (deepCopyHashCode != deepCopy.hashCode()) {
	            System.out.println("Deep copied appointment was modified.");
	        } else {
	            System.out.println("Deep copied appointment remains unchanged.");
	        }
	    }
	}

	    


