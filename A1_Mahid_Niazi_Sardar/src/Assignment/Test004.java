package Assignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
/**
 * 
 * @author Mahid Niazi Sardar
 * Student ID: 2226124
 * Date of Submission : 27/10/2023
 * Module: SWE5202 Data Structures and Algorithms
 *
 */

/**
 * 
 * Stage 4
 *
 */

public class Test004 {

    /**
     * 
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
    	
    	/**
    	 *  Test004 Class is use to test the following
    	 * sort appointment both in array and arrayList
    	 * search for appointments like search Appointment and it's clone.
    	 * @param args
    	 */
        public static void main(String[] args) {
        	
            // Create an ArrayList of Appointment objects
            ArrayList<Appointment> appointmentList = new ArrayList<>();

            // Populate the ArrayList with Appointment objects
            // (You can add your Appointment objects here)
            Appointment app1 = new Appointment("John Topley", "Meeting 1", new Date(10,10,2020), new Time(14, 30), new MeetingRoom("B1-05"));
            Appointment app2 = new Appointment("Alice Smith", "Meeting 2", new Date(10,10,2023), new Time(9, 45), new MeetingRoom("C2-08"));
            Appointment app3 = new Appointment("Bob Johnson", "Meeting 3", new Date(04,01,2021), new Time(11, 15), new MeetingRoom("T4-34"));
            Appointment app4 = new Appointment("Steve Brown", "Meeting 4", new Date(20,10,2022), new Time(10, 30), new MeetingRoom("B2-02"));
            Appointment app5 = new Appointment("Raja Maddi", "Meeting 5", new Date(15,10,2022), new Time(14, 30), new MeetingRoom("B1-05"));
            Appointment app6 = new Appointment("Rana Sarfraz", "Meeting 6", new Date(10,10,2021), new Time(13, 30), new MeetingRoom("A1-01"));
            Appointment app7 = new Appointment("Chaudhary Shoaib", "Meeting 7", new Date(20,10,2020), new Time(15, 30), new MeetingRoom("C1-03"));
            Appointment app8 = new Appointment("Dani Butt", "Meeting 8", new Date(11,07,2022), new Time(12, 45), new MeetingRoom("B1-01"));
            Appointment app9 = new Appointment("Veera Jutt", "Meeting 9", new Date(12,06,2023), new Time(11, 30), new MeetingRoom("A1-05"));
            appointmentList.add(app1);
            appointmentList.add(app2);
            appointmentList.add(app3);
            appointmentList.add(app4);
            appointmentList.add(app5);
            appointmentList.add(app6);
            appointmentList.add(app7);
            appointmentList.add(app8);
            appointmentList.add(app9);
            
         // Create an array to store Appointment objects
            Appointment[] appointmentArray = new Appointment[appointmentList.size()];

            // Copy the ArrayList to the array
            appointmentArray = appointmentList.toArray(appointmentArray);

            // Sort the ArrayList of Appointment objects using SortByRoomFloor
            Collections.sort(appointmentList, new SortByRoomFloor());

            // Sort the array of Appointment objects using SortByRoomFloor
            Arrays.sort(appointmentArray, new SortByRoomFloor());

            // Display the sorted Appointment objects from the ArrayList
            System.out.println("Sorted Appointments in ArrayList (by Room Floor and Room Name):");
            for (Appointment appointment : appointmentList) {
                System.out.println(appointment);
            }

            // Display the sorted Appointment objects from the array
            System.out.println("\nSorted Appointments in Array (by Room Floor and Room Name):");
            for (Appointment appointment : appointmentArray) {
                System.out.println(appointment);
            }
            
            /**
             *        // Search for searchAppointment in the ArrayList
             */
            
            // Date to search for
            Date searchDate = new Date(10,10,2020);
         // Perform binary search by date in the ArrayList
            int resultIndexInArrayList = binarySearchByDate(appointmentList.toArray(new Appointment[0]), searchDate);

            if (resultIndexInArrayList != -1) {
                System.out.println("Appointment found in the ArrayList at index: " + resultIndexInArrayList);
                System.out.println(appointmentList.get(resultIndexInArrayList));
            } else {
                System.out.println("Appointment not found in the ArrayList.");
            }

            
            // creating search Appointment and it's clone.
            
            // search Appointment
            Appointment[] searchAppointment = new Appointment[appointmentList.size()];
            for (int i = 0; i < appointmentList.size(); i++) {
                searchAppointment[i] = new Appointment(appointmentList.get(i));
            }
            // Search Appointment Clone
            Appointment[] searchAppointmentClone = new Appointment[searchAppointment.length];
            for (int i = 0; i < searchAppointment.length; i++) {
                searchAppointmentClone[i] = new Appointment(searchAppointment[i]);
            }
          //After the sorting, search for the objects of searchAppointment and searchAppointmentClone in both the array and Arraylist. Demonstrate that they have been found
            
            // Perform binary search by date in the searchAppointment Array
               int resultsearchAppointment = binarySearchByDate(appointmentList.toArray(new Appointment[0]), searchDate);

               if (resultsearchAppointment != -1) {
                   System.out.println("Appointment found in the searchAppointment at index: " + resultsearchAppointment);
                   System.out.println(appointmentList.get(resultsearchAppointment));
               } else {
                   System.out.println("Appointment not found in the ArrayList.");
               }
               

               // Perform binary search by date in the searchAppointment Array
               int resultsearchAppointmentClone = binarySearchByDate(appointmentList.toArray(new Appointment[1]), searchDate);

               if (resultsearchAppointmentClone != -1) {
                   System.out.println("Appointment found in the searchAppointment Clone at index: " + resultsearchAppointmentClone);
                   System.out.println(appointmentList.get(resultsearchAppointmentClone));
               } else {
                   System.out.println("Appointment not found in the ArrayList.");
               }
               
               
               
               
           }
        }

            
            
            
            
//        /**
//         * Comparator class to sort Appointment objects by room floor and room name.
//         */
//        public class SortByRoomFloor implements Comparator<Appointment> {
//            @Override
//            public int compare(Appointment appointment1, Appointment appointment2) {
//                int floorComparison = appointment1.getRoom().getRoomName().substring(0, 1)
//                        .compareTo(appointment2.getRoom().getRoomName().substring(0, 1));
//                if (floorComparison == 0) {
//                    return appointment1.getRoom().getRoomName().compareTo(appointment2.getRoom().getRoomName());
//                }
//                return floorComparison;
//            }
//            }
        
            
            
            
        
    