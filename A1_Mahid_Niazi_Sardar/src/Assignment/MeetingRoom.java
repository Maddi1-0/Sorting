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
* MeetingRoom Class is used to set and get MeetingRoom for the Appointments
*/

/**
 * Cloneable Interface MeetingRoom
 */

/**
 * Comparable interface MeetingRoom 
 */

public class MeetingRoom implements Cloneable, Comparable<MeetingRoom>{
	private String roomName;

	/**
	 * Default constructor
	 * Defines 1 parameter
	 */
	
	public MeetingRoom() {
	    this.roomName = "";
	}
	
	/**
	 * Parameterise Constructor
	 * @param roomName to get the room name
	 */

	public MeetingRoom(String roomName) {
	    setRoomName(roomName);
	}
	
	/**
	 * Shallow copy constructor MeetingRoom
	 * @param rn (roomName)
	 */

	
	public MeetingRoom(MeetingRoom rn) {
	    this.roomName = rn.roomName;
	}
	
	/**
	 * Getter method to getRoomName 
	 * @return roomName
	 */

	public String getRoomName() {
	    return roomName;
	}
	
	/**
	 * method setRoomName will set the room name and also check for the correct format.
	 * @param roomName
	 */

	public void setRoomName(String roomName) {
	    if (isValidRoomName(roomName)) {
	        this.roomName = roomName;
	    } else {
	        throw new IllegalArgumentException("Invalid room name format. Use e.g., B1-05, C2-08, or T4-34.");
	    }
	}
	
	/**
	 * Define a regular expression pattern for valid room names (B1-05, C2-08, T4-34)
	 * @param roomName
	 * @return
	 */

	private boolean isValidRoomName(String roomName) {
	    
	    String regex = "^[A-Z][0-9]-[0-9]{2}$";
	    return roomName.matches(regex);
	}

	/**
	 * print the roomName in a user friendly way.
	 */

	public String toString() {
	    return roomName;
	}
	
	/**
     * Clone method use to achieve cloning in MeetingRoom.
     */
	
    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
    
    /**
     * Comparable method used to compare MeetingRoom.
     */

	@Override
	public int compareTo(MeetingRoom otherRoom) {
	    // Compare room names lexicographically
	    return this.roomName.compareTo(otherRoom.getRoomName());
	}


}
