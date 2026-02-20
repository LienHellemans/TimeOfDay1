package timeofday;

/**
 * Elke instantie van deze klasse slaat een 
 * tijdstip op gegeven door een aantal uren en 
 * een aantal minuten. 
 * 
 * @invar | 0 <= getHours() && getHours() <= 23
 * @invar | 0 <= getMinutes() && getMinutes() <= 59
 */
public class TimeOfDay {
	
	public int getHours() {throw new RuntimeException("Not yet implemented");}
	
	public int getMinutes() {throw new RuntimeException("Not yet implemented");}
	/**
	 * Initialiseert dit object met het gegeven aantal uren en minuten
	 * 
	 * @pre | 0 <= hours && hours <= 23
	 * @pre | 0 <= minutes && minutes <= 59
	 * @post | getHours() == hours
	 * @post | getMinutes() == minutes 
	 */
	public TimeOfDay(int hours, int minutes) {throw new RuntimeException("Not yet implemented");}
	/**
	 * Stelt de uren in op het gegeven aantal.
	 * 
	 * @pre | 0<= hours && hours <= 23
	 * @mutates | this
	 * @post | getHours() == hours 
	 * @post | getMinutes() == old(getMinutes())
	 */
	public void setHours(int hours) {throw new RuntimeException("Not yet implemented");}
	
	/**
	 * Stelt de minuten in op het gegeven aantal. 
	 * 
	 * @pre | 0 <= minutes && minutes <= 59 
	 * @mutates | this
	 * @post | getHours() == old(getHours())
	 * @post | getMinutes() == minutes
	 */
	public void setMinutes(int minutes) {throw new RuntimeException("Not yet implemented");}
	
}
