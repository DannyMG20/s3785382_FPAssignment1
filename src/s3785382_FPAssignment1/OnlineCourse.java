package s3785382_FPAssignment1;

public class OnlineCourse extends Course {

	public OnlineCourse(String courseName, String year, DeliveryMode deilveryMode, String dayOfLecture,
			double timeOfLecture, int durationHour, int capacity, int currentEnrolments) {
		super(courseName, year, deilveryMode, dayOfLecture, timeOfLecture, durationHour, capacity, currentEnrolments);
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean canEnrol() {
		return false;
	}

}
