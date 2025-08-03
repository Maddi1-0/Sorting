package Assignment;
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
 * Comparator Class SortByRoomFloor
 */

public class SortByRoomFloor implements Comparator<Appointment> {
	/**
	 * Compare method used to compare Appointments, If floors are the same, compare room names alphabetically
	 */
	
	@Override
    public int compare(Appointment appointment1, Appointment appointment2) {
        // Extract floor numbers from room names (e.g., "B1-05" -> 1)
        int floor1 = getFloorNumber(appointment1.getRoom().getRoomName());
        int floor2 = getFloorNumber(appointment2.getRoom().getRoomName());

        if (floor1 < floor2) {
            return -1;
        } else if (floor1 > floor2) {
            return 1;
        } else {
            // If floors are the same, compare room names alphabetically
            return appointment1.getRoom().getRoomName().compareTo(appointment2.getRoom().getRoomName());
        }
    }
	
	
	
	/**
	 * 
	 * @param room
	 * @return invalid room names
	 */

    private int getFloorNumber(String room) {
        try {
            return Integer.parseInt(room.split("-")[0].substring(1));
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            return 0; // Handle invalid room names gracefully
        }
    }

}
