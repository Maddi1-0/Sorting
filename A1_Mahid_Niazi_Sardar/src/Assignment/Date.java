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
 * 
 * Date Class is use to set and get dates for an appointment
 *
 */

/**
 * 
 * Cloneable Interface Date which is use to achieve cloning in Date
 *
 */

/**
 * 
 * Comparable Interface Date
 *
 */



public class Date implements Cloneable, Comparable<Date> {
	private int day;   // day of the month (1-31)
	private int month; // month of the year (1-12)
	private int year;  // year (e.g., 2008)

	/**
	 * Default constructor
	 * Defines 3 parameter.
	 */
	
	public Date() {
	    this.day = 15;      // Default day
	    this.month = 15;    // Default month
	    this.year = 1990;  // Default year
	}
	
	/**
	 * 
	 * @param day (day of the month (1-31))
	 * @param month (month of the year (1-12))
	 * @param year  (year (e.g., 2008))
	 */

	
	public Date(int day, int month, int year) {
	    setDay(day);
	    setMonth(month);
	    setYear(year);
	}
	
	/**
	 * Shallow copy constructor Date
	 * @param da (Date)
	 */

	
	public Date(Date da) {
	    this.day = da.day;
	    this.month = da.month;
	    this.year = da.year;
	}

	/**
	 * Getter and Setter methods for day, month, and year
	 * 
	 */
	/**
	 * getDat method 
	 * @return day
	 */

	
	public int getDay() {
	    return day;
	}
	
	/**
	 * setDay method which also check for a day not less then 1 and greater then 31.
	 * @param day
	 */

	
	public void setDay(int day) {
	    if (day >= 1 && day <= 31) {
	        this.day = day;
	    } else {
	        throw new IllegalArgumentException("Day must be between 1 and 31.");
	    }
	}
	
	/**
	 * getMonth method will get the month
	 * @return month
	 */

	public int getMonth() {
	    return month;
	}
	
	/**
	 * setMonth Method
	 * @param month
	 */

	
	public void setMonth(int month) {
	    if (month >= 1 && month <= 12) {
	        this.month = month;
	    } else {
	        throw new IllegalArgumentException("Month must be between 1 and 12.");
	    }
	}
	
	/**
	 * getYear method
	 * @return year
	 */

	public int getYear() {
	    return year;
	}
	
	/**
	 * setYear method 
	 * @param year
	 */

	
	public void setYear(int year) {
	    this.year = year;
	}

	/**
	*  Method to display the date in a user-friendly format
	*/
	public String toString() {
	    return String.format("%02d/%02d/%04d", day, month, year);
	}
	
	/**
     * The below method is used to achieve cloning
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
     * The method below is been used to compare date.
     */
    @Override
    public int compareTo(Date otherDate) {
        // Combine year, month, and day into a long integer for comparison.
        long thisDateValue = (long) this.year * 10000 + this.month * 100 + this.day;
        long otherDateValue = (long) otherDate.getYear() * 10000 + otherDate.getMonth() * 100 + otherDate.getDay();

        return Long.compare(thisDateValue, otherDateValue);
    }


	


}
