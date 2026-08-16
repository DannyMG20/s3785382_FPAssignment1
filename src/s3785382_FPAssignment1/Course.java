package s3785382_FPAssignment1;

import java.time.LocalTime;
import java.time.Duration;


/**
 * This abstract class contains common attributes, constructors, and eligibility rules for different Courses
 * 
 * @author Danial Gibson
 * @version 1.0
 */
public abstract class Course {
	
	/**
	 * Enumeration defining the 2 delivery modes
	 */
	public enum DeliveryMode {
		FACE_TO_FACE,
		ONLINE
	}
	
	private String courseName;
	private String year;
	private DeliveryMode deliveryMode;
	private String dayOfLecture;
	private LocalTime timeOfLecture;
	private Duration durationHour;
	private int capacity;
	private int currentEnrolments;
	
	/**
	 * Constructs a Course instance with the specified core details.
	 * 
	 * @param courseName			The name of the course
	 * @param year					The academic year
	 * @param deliveryMode			The mode of delivery (Face-to-face or Online)
	 * @param dayOfLecture			The scheduled day for the lecture
	 * @param timeOfLecture			The start time of the lecture (expressed as a decimal in the program)
	 * @param durationHour			The duration of the lecture in hours (expressed as a decimal in the program)
	 * @param capacity				The maximum capacity (or -1 for online)
	 * @param currentEnrolments		The current number of enrolled students
	 */
	public Course(String courseName, String year, DeliveryMode deliveryMode, String dayOfLecture, LocalTime timeOfLecture, Duration durationHour, int capacity, int currentEnrolments) {
		this.courseName = courseName;
		this.year = year;
        this.deliveryMode = deliveryMode;
        this.dayOfLecture = dayOfLecture;
        this.timeOfLecture = timeOfLecture;
        this.durationHour = durationHour;
        this.capacity = capacity;
        this.currentEnrolments = currentEnrolments;
	}
	
	
	public abstract boolean canEnrol();
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// Getters
	public String getCourseName() { return courseName; }
    public String getYear() { return year; }
    public DeliveryMode getDeliveryMode() { return deliveryMode; }
    public String getDayOfLecture() { return dayOfLecture; }
    public LocalTime getTimeOfLecture() { return timeOfLecture; }
    public Duration getDurationHour() { return durationHour; }
    public int getCapacity() { return capacity; }
    public int getCurrentEnrolments() { return currentEnrolments; }

	
    
    //Setters
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public void setDeliveryMode(DeliveryMode deliveryMode) {
		this.deliveryMode = deliveryMode;
	}
	public void setDayOfLecture(String dayOfLecture) {
		this.dayOfLecture = dayOfLecture;
	}
	public void setTimeOfLecture(LocalTime timeOfLecture) {
		this.timeOfLecture = timeOfLecture;
	}
	public void setDurationHour(Duration durationHour) {
		this.durationHour = durationHour;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	public void setCurrentEnrolments(int currentEnrolments) {
		this.currentEnrolments = currentEnrolments;
	}
	
	
	
	

}
