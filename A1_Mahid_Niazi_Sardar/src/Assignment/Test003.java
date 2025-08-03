package Assignment;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * 
 * @author Mahid Niazi Sardar
 * Student ID: 2226124
 * Date of Submission : 27/10/2023
 * Module: SWE5202 Data Structures and Algorithms
 *
 */

/**
 * Stage 3 
 *  
 */
public class Test003 {
	/**
	 * Test003 class is use to test the following:
 	* An ArrayList of Appointment objects
 	* An array of Appointment objects (same objects, in the same original order as the ArrayList)
 	* Create an Appointment reference called searchAppointment and assign it a reference to an unsorted Appointment 
 	   object.
 	* Create another Appointment reference called searchAppointmentClone and assign it the clone of searchAppointment.
 	* At Last, search for the objects of searchAppointment and searchAppointmentClone in both the array and Arraylist. Demonstrate that they have been found. 
	 * @param appointments
	 * @param targetDate
	 * @return
	 */
	public static int binarySearchByDate(Appointment[] appointments, Date targetDate) {
	    int left = 0;
	    int right = appointments.length - 1;

	    while (left <= right) {
	        int mid = left + (right - left) / 2;
	        int comparison = appointments[mid].getDate().compareTo(targetDate);

	        if (comparison == 0) {
	            return mid; // Found the target appointment
	        } else if (comparison < 0) {
	            left = mid + 1;
	        } else {
	            right = mid - 1;
	        }
	    }

	    return -1; // Target appointment not found
	}

    public static void main(String[] args) {
    	
        // Create a few Time objects
        Time time2 = new Time(9, 45);
        Time time3 = new Time(11, 15);
        Time time1 = new Time(14, 30);
        
        // Create a few Date  objects
        Date date1 = new Date(01,10,2018);
        Date date2 = new Date(19,10,2020);
        Date date3 = new Date(20,10,2019);


        // Create Appointment objects
        Appointment appointment1 = new Appointment("John Topley", "Meeting 1", date1, time1, new MeetingRoom("B1-05"));
        Appointment appointment2 = new Appointment("Alice Smith", "Meeting 2", date2, time2, new MeetingRoom("C2-08"));
        Appointment appointment3 = new Appointment("Bob Johnson", "Meeting 3", date3, time3, new MeetingRoom("T4-34"));
        Appointment appointment4 = new Appointment("Steve Brown", "Meeting 4", new Date(20,10,2022), new Time(10, 30), new MeetingRoom("B2-02"));
        Appointment appointment5 = new Appointment("Raja Maddi", "Meeting 5", new Date(15,10,2022), new Time(14, 30), new MeetingRoom("B1-05"));
        Appointment appointment6 = new Appointment("Rana Sarfraz", "Meeting 6", new Date(10,10,2021), new Time(13, 30), new MeetingRoom("A1-01"));
        Appointment appointment7 = new Appointment("Chaudhary Shoaib", "Meeting 7", new Date(20,10,2020), new Time(15, 30), new MeetingRoom("C1-03"));
        Appointment appointment8 = new Appointment("Dani Butt", "Meeting 8", new Date(11,07,2022), new Time(12, 45), new MeetingRoom("B1-01"));
        Appointment appointment9 = new Appointment("Veera Jutt", "Meeting 9", new Date(12,06,2023), new Time(11, 30), new MeetingRoom("A1-05"));
        
       
        // Create an ArrayList to store the appointments
        ArrayList<Appointment> appointmentList = new ArrayList<>();
        appointmentList.add(appointment1);
        appointmentList.add(appointment2);
        appointmentList.add(appointment3);
        appointmentList.add(appointment4);
        appointmentList.add(appointment5);
        appointmentList.add(appointment6);
        appointmentList.add(appointment7);
        appointmentList.add(appointment8);
        appointmentList.add(appointment9);
 
        
        // Create an array of Appointment objects with the same objects in the same original order
    
        Appointment[] appointmentArray = new Appointment[]{appointment1, appointment2, appointment3, appointment4, appointment5, appointment6, appointment7, appointment8, appointment9};
       
        
        // looping through the appointments from the ArrayList
        System.out.println("\nAppointments in ArrayList: \n");
        for (Appointment appointment : appointmentList) {
            System.out.println(appointment);
        }

        //  looping through the appointments from the array
        System.out.println("\nAppointments in Array:\n");
        for (Appointment appointment : appointmentArray) {
            System.out.println(appointment);
        }
        
        // Create unsorted Appointment object from above appointments objects.
        Appointment[] unsortedAppointment = new Appointment[]{appointment1, appointment2, appointment3};
        
        // Create an unsorted Appointment reference and assign it the unsorted Appointment object
        Appointment [] searchAppointment = unsortedAppointment;
        
        // Access and display the unsorted Appointment
        System.out.println("\nUnsorted Appointment:\n");
        
        //System.out.println(searchAppointment);
        for (Appointment appointment : searchAppointment) {
   
        	System.out.println(
        			appointment.getName()+"\n"+
        			appointment.getPurpose()+"\n"+
        			appointment.getDate()+"\n"+
        			appointment.getTime()+"\n"+
        			appointment.getRoom()
        			);
        }
        
        // (b) Create a clone of the searchAppointment
        Appointment[] searchAppointmentClone = searchAppointment.clone();
        
        System.out.println("\nClone of searchAppointment:\n");
        for (Appointment appointment : searchAppointmentClone) {
        	   
        	System.out.println(
        			appointment.getName()+"\n"+
                	appointment.getPurpose()+"\n"+
               		appointment.getDate()+"\n"+
           			appointment.getTime()+"\n"+
                	appointment.getRoom()
        			);
        }

        // Sort the ArrayList of Appointment objects and it will sort the objects on Date
        Collections.sort(appointmentList);

        // Sort the array of Appointment objects and it will sort the object on Date.
        Arrays.sort(appointmentArray);

        // Display the sorted Appointment objects from the ArrayList using a for-each loop
   
        int index = 0;
        System.out.println("\nSorted Appointments in ArrayList:\n");
        for (Appointment appointment : appointmentList) {
        	System.out.print(index+" - ");
            System.out.println(appointment);
            index++;
        }
        
        
        // Display the sorted Appointment objects from the array
        System.out.println("\nSorted Appointments in Array:\n");
        for(int i = 0; i < appointmentArray.length; i++)
        {
        	System.out.print(i+" - ");
            System.out.println(appointmentArray[i]);
        }
        
       
        /*
        Define and Search the searchAppointment and searchAppointmentClone objects in Array of Appointments
        */

        // Date to search for
        Date searchDate = new Date(19, 10, 2020);
     // Perform binary search by date in the ArrayList
        int resultIndexInArrayList = binarySearchByDate(appointmentList.toArray(new Appointment[0]), searchDate);

        if (resultIndexInArrayList != -1) {
            System.out.println("Appointment found in the ArrayList at index: " + resultIndexInArrayList);
            System.out.println(appointmentList.get(resultIndexInArrayList));
        } else {
            System.out.println("Appointment not found in the ArrayList.");
        }

        // Perform binary search by date in the Array
        int resultIndexInArray = binarySearchByDate(appointmentArray, searchDate);

        if (resultIndexInArray != -1) {
            System.out.println("Appointment found in the Array at index: " + resultIndexInArray);
            System.out.println(appointmentArray[resultIndexInArray]);
        } else {
            System.out.println("Appointment not found in the Array.");
        }
     // Perform binary search by date in the ArrayList for searchAppointmentClone
        int resultIndexInArrayListClone = binarySearchByDate(appointmentList.toArray(new Appointment[0]), searchDate);

        if (resultIndexInArrayListClone != -1) {
            System.out.println("Appointment (searchAppointmentClone) found in the ArrayList at index: " + resultIndexInArrayListClone);
            System.out.println(appointmentList.get(resultIndexInArrayListClone));
        } else {
            System.out.println("Appointment (searchAppointmentClone) not found in the ArrayList.");
        }

        // Perform binary search by date in the Array for searchAppointmentClone
        int resultIndexInArrayClone = binarySearchByDate(appointmentArray, searchDate);

        if (resultIndexInArrayClone != -1) {
            System.out.println("Appointment (searchAppointmentClone) found in the Array at index: " + resultIndexInArrayClone);
            System.out.println(appointmentArray[resultIndexInArrayClone]);
        } else {
            System.out.println("Appointment (searchAppointmentClone) not found in the Array.");
        }
        
  
    }

}