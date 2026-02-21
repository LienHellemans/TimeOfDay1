package timeofday;

/**
 * Elke instantie van deze klasse slaat een 
 * tijdstip op gegeven door een geheel aantal uren tussen 0 en 23 en 
 * een aantal minuten tussen 0 en 59. 
 * 
 * @invar | 0 <= getHours() && getHours() <= 23
 * @invar | 0 <= getMinutes() && getMinutes() <= 59
 */
public class TimeOfDay {
	
	/**
	 * @invar | 0 <= minutesSinceMidnight
	 * @invar | minutesSinceMidnight  < 24 * 60
	 */
	private int minutesSinceMidnight;
	
	public int getHours() {return minutesSinceMidnight / 60 ;}
	
	public int getMinutes() {return minutesSinceMidnight % 60;}
	/**
	 * Initialiseert het object met het gegeven aantal uren en minuten
	 * 
	 *
	 * @throws IllegalArgumentException 
	 *     | hours < 0 || hours > 23
	 * @throws IllegalArgumentException
	 *     | minutes < 0 || minutes > 59
	 * @post | getHours() == hours
	 * @post | getMinutes() == minutes 
	 */
	public TimeOfDay(int hours, int minutes) {
		if (hours < 0 || 23 < hours )
			throw new IllegalArgumentException("'hours' is out of range"); 
		if (minutes < 0 || 59 <  minutes)
			throw new IllegalArgumentException("'minutes' is out of range"); 
		
		minutesSinceMidnight = hours * 60 + minutes; 
	}
	/**
	 * Stelt de uren in op het gegeven aantal.
	 * 
	 * @pre | 0<= hours && hours <= 23
	 * @mutates | this
	 * @post | getHours() == hours 
	 * @post | getMinutes() == old(getMinutes())
	 */
	public void setHours(int hours) {
		minutesSinceMidnight = hours * 60 + minutesSinceMidnight % 60;
	}
		
	/**
	 * Stelt de minuten in op het gegeven aantal. 
	 * 
	 * @pre | 0 <= minutes && minutes <= 59 
	 * @mutates | this
	 * @post | getHours() == old(getHours())
	 * @post | getMinutes() == minutes
	 */
	public void setMinutes(int minutes) {
		minutesSinceMidnight = minutesSinceMidnight / 60 * 60 + minutes;
	}
	
}
