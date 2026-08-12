package s3785382_FPAssignment1;
import java.time.LocalDate;

public abstract class Course {
	
	public enum DeliveryMode {
		FACE_TO_FACE,
		ONLINE
	}
	
	private String courseName;
	private String year;
	private DeliveryMode deliveryMode;
	private String dayOfLecture;
	private double timeOfLecture;
	private int durationHour;
	private int capacity;
	private int currentEnrolments;
	
	// Constructor
	public Course(String courseName, String year, DeliveryMode deilveryMode, String dayOfLecture, double timeOfLecture, int durationHour, int capacity, int currentEnrolments) {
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
    public double getTimeOfLecture() { return timeOfLecture; }
    public int getDurationHour() { return durationHour; }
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
	public void setTimeOfLecture(double timeOfLecture) {
		this.timeOfLecture = timeOfLecture;
	}
	public void setDurationHour(int durationHour) {
		this.durationHour = durationHour;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	public void setCurrentEnrolments(int currentEnrolments) {
		this.currentEnrolments = currentEnrolments;
	}
	
	
	
	

}
