package Assignment;

import java.util.Objects;
/**
 * 
 * @author Mahid Niazi Sardar
 * Student ID: 2226124
 * Date of Submission : 27/10/2023
 * Module: SWE5202 Data Structures and Algorithms
 *
 */


/**
 * Appointment Class is used to make an Appointment
 */

/**
 * Cloneable Appointment Interface  
 */

/**
 *  Comparable interface Appointment
 */

public class Appointment implements Cloneable, Comparable<Appointment> {
	private String name;         // Who to meet
    private String purpose;      // Purpose of appointment
    private Date date;           // Date of appointment
    private Time time;           // Time of appointment
    private MeetingRoom room;    // Where to meet
	private int customHashCode;
   
    
    /**
     * Default constructor
     * Defines 5 parameters 
     */
    
    
    public Appointment() {
        this.name = "";
        this.purpose = "";
        this.date = new Date();  
        this.time = new Time();  
        this.room = new MeetingRoom();
       
    }
    
    /**
     * Parameterise  Constructor
     * @param name Who to meet
     * @param purpose Purpose of appointment
     * @param date Date of appointment
     * @param time Time of appointment
     * @param room Where to meet
     */
    
    
    public Appointment(String name, String purpose, Date date, Time time, MeetingRoom room) {
        this.name = name;
        this.purpose = purpose;
        this.date = date;
        this.time = time;
        this.room = room;
        
    }
    
    /**
     *  Shallow copy constructor Appointment
     * @param app
     */
    
    
    public Appointment(Appointment app) {
        this.name = app.name;
        this.purpose = app.purpose;
        this.time = app.time;
        this.room = app.room;
    }
    
    /**
     * getName method to retrieve the MeetingRoom Name 
     * @return name
     */

    
    public String getName() {
        return name;
    }
    
    /**
     * setName method to set a roomName for a Meeting Room
     * @param name
     */
    
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * getPurpose method is used to retrieve the Purpose of the meeting
     * @return purpose
     */
    
   
    public String getPurpose() {
        return purpose;
    }
    
    /**
     * setPurpose method is use to add a purpose to the new appointment Object.
     * @param purpose
     */
    
    
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
    
    /**
     * getDate method
     * @return date 
     */

    public Date getDate() {
        return date;
    }
    
    /**
     * setDate method
     * @param date
     */
    
    
    public void setDate(Date date) {
        this.date = date;
    }
    
    /**
     * getTime method
     * @return time
     */
   
    public Time getTime() {
        return time;
    }
    
    /**
     * setTime method
     * @param time
     */
    
    public void setTime(Time time) {
        this.time = time;
    }
    
    /**
     * getRoom method
     * @return room
     */
    
    public MeetingRoom getRoom() {
        return room;
    }
    
    /**
     * setRoom method
     * @param room
     */
    
    public void setRoom(MeetingRoom room) {
        this.room = room;
    }
    
    /**
     * HashCode objects
     */
    
//    @Override
//    public int hashCode() {
//        return Math.abs(Objects.hash(name, purpose, date, time, room));
//    }

    /**
     * Method to display the Appointment fields in a user-friendly format
     */
    @Override
    public String toString() {
        return "Appointment Details: \n" +
                "Name: " + name + "\n" +
                "Purpose: " + purpose + "\n" +
                "Date: " + date + "\n" +
                "Time: " + time + "\n" +
                "Room: " + room;
    }
    
    
    /**
     * Method use to achieve the Appointment cloning 
     */
    
    
    @Override
    public Object clone() {
        try {
            // Perform deep copy
            Appointment clonedAppointment = (Appointment) super.clone();
            clonedAppointment.date = (Date) this.date.clone();
            clonedAppointment.time = (Time) this.time.clone();
            clonedAppointment.room = (MeetingRoom) this.room.clone();
         // Set a custom hash code (you can use any logic to compute it)
            clonedAppointment.setCustomHashCode(Objects.hash(clonedAppointment.name, clonedAppointment.purpose, clonedAppointment.date, clonedAppointment.time, clonedAppointment.room));
            return clonedAppointment;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
    
//    @Override
//    public Object clone() {
//        try {
//            return super.clone();
//        } catch (CloneNotSupportedException e) {
//            throw new AssertionError("Clone not supported");
//        }
//    }
    
//    @Override
//    public int hashCode() {
//    	 return Math.abs(Objects.hash(name, purpose, date, time, room));
//    }
    
    /**
     * Method use to achieve the Appointment comparable.
     */
    
    @Override
    public int compareTo(Appointment otherAppointment) {
        int dateComparison = this.date.compareTo(otherAppointment.getDate());

        if (dateComparison == 0) {
            return this.time.compareTo(otherAppointment.getTime());
        } else {
            return dateComparison;
        }
    }

	public int getCustomHashCode() {
		return customHashCode;
	}

	public void setCustomHashCode(int customHashCode) {
		this.customHashCode = customHashCode;
	}


}
