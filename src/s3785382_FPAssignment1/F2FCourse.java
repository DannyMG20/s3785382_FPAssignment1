package s3785382_FPAssignment1;

import java.time.LocalTime;
import java.time.Duration;

/**
 * Face-to-face course, extends the abstract Course Class
 * with capacity-based enrolment validation rule
 * 
 * @author Danial Gibson
 * @version 1.0
 */
public class F2FCourse extends Course {

	/**
	 * Constructs a Face-to-face course instance with specific details.
	 * 
	 * @param courseName        The name of the course
	 * @param year              The academic year
	 * @param deliveryMode      The mode of delivery (FACE_TO_FACE)
	 * @param dayOfLecture      The scheduled day for the lecture
	 * @param timeOfLecture     The start time of the lecture
	 * @param durationHour      The duration of the lecture
	 * @param capacity          The maximum student capacity limit
	 * @param currentEnrolments The current number of enrolled students
	 */
	public F2FCourse(String courseName, String year, DeliveryMode deilveryMode, String dayOfLecture,
			LocalTime timeOfLecture, Duration durationHour, int capacity, int currentEnrolments) {
		super(courseName, year, deilveryMode, dayOfLecture, timeOfLecture, durationHour, capacity, currentEnrolments);
	}

	
	/**
	 * Determines if a student can enrol based on whether
	 * the current enrolments are less than the max capacity
	 * 
	 * @return true if space is available, false otherwise
	 */
	@Override
	public boolean canEnrol() {
		return getCurrentEnrolments() < getCapacity();
	}

}
