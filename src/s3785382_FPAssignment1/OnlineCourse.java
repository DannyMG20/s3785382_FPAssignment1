package s3785382_FPAssignment1;

import java.time.LocalTime;
import java.time.Duration;

/**
 * Online course, extends the abstract Course Class
 * where enrolment capacity limits do not apply
 * 
 * @author Danial Gibson
 * @version 1.0
 */
public class OnlineCourse extends Course {

	/**
	 * Constructs an Online course instance with specified details.
	 * 
	 * @param courseName        The name of the course
	 * @param year              The academic year
	 * @param deliveryMode      The mode of delivery (ONLINE)
	 * @param dayOfLecture      The scheduled day for the lecture module
	 * @param timeOfLecture     The scheduled time for online delivery/consultation
	 * @param durationHour      The duration of the session
	 * @param capacity          The capacity (typically -1 for unconstrained online courses)
	 * @param currentEnrolments The current number of enrolled students
	 */
	public OnlineCourse(String courseName, String year, DeliveryMode deilveryMode, String dayOfLecture,
			LocalTime timeOfLecture, Duration durationHour, int capacity, int currentEnrolments) {
		super(courseName, year, deilveryMode, dayOfLecture, timeOfLecture, durationHour, capacity, currentEnrolments);
	}

	/**
	 * Determines if a student can enrol. Online courses do not have 
	 * physical capacity constraints, so enrolment is always permitted.
	 * 
	 * @return always true
	 */
	@Override
	public boolean canEnrol() {
		return true;
	}

}
