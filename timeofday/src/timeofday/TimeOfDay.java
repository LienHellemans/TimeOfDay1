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
	// representatieinvarianten schrijven want niet alle rauwe zijn geldig
	/**
	 * @invar | 0<= hours && hours <= 23
	 * @invar | 0 <=  minutes && minutes <= 59
	 */
	// de rauwe concretetoestandruimte definiëren
	private int hours; 
	private int minutes; 
	
	public int getHours() 
	{return hours;}
	
	public int getMinutes() 
	{return minutes;}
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
		
		this.hours = hours; 
		this.minutes = minutes;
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
		this.hours = hours;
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
		this.minutes = minutes;
	}
	
}
