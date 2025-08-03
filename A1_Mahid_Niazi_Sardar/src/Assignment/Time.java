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
 *  Time class is use to get and set time for the appointments
*/

/**
 * The Cloneable Time method is use to achieve cloning in Time interface
 */

/**
 * Comparable Interface Time
 */


public class Time implements Cloneable, Comparable<Time> {
private int hour;    // hour in the day (0-23)
private int minute;  // minute within the hour (0-59)

/**
 * Default constructor
 */

public Time() {
this.hour = 0;        // Default hour
this.minute = 0;      // Default minute
}

/**
 * Parameterise Constructor
 * @param hour
 * @param minute
 */

public Time(int hour, int minute) {
setHour(hour);
setMinute(minute);
}

/**
 * Shallow copy constructor Time 
 * @param ti (time)
 */


public Time(Time ti) {
this.hour = ti.hour;
this.minute = ti.minute;
}

/**
	* 	Getter and Setter methods for hour and minute
*/

//getHour Method
public int getHour() {
return hour;
}

//setHours Method
public void setHour(int hour) {
if (hour >= 0 && hour <= 23) {
    this.hour = hour;
} else {
    throw new IllegalArgumentException("Hour must be between 0 and 23.");
}
}

//getMinute method
public int getMinute() {
return minute;
}

//setMinute Method
public void setMinute(int minute) {
if (minute >= 0 && minute <= 59) {
    this.minute = minute;
} else {
    throw new IllegalArgumentException("Minute must be between 0 and 59.");
}
}

/**
	* Method to display the time in a user-friendly format
*/
public String toString() {
return String.format("%02d:%02d", hour, minute);
}

/**
 * Method used to achieve the cloning in Time  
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
 *  Method used to compare
 */

@Override
public int compareTo(Time otherTime) {
    // Combine hour and minute into a long integer for comparison.
    long thisTimeValue = (long) this.hour * 100 + this.minute;
    long otherTimeValue = (long) otherTime.getHour() * 100 + otherTime.getMinute();

    return Long.compare(thisTimeValue, otherTimeValue);
}


}

