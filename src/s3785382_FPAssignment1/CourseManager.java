package s3785382_FPAssignment1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the collection of available and enrolled courses, handling
 * CSV data parsing, keyword searching, capacity limits, and time overlap checks
 * 
 * @author Danial Gibson
 * @version 1.0
 */
public class CourseManager {
	private List<Course> availableCourses;
	private List<Course> enrolledCourses;
	
	/**
	 * Initialises the course manager and loads course data from the given path
	 * 
	 * @param csvFilePath the file path to course-1.csv
	 */
	public CourseManager(String csvFilePath) {
		availableCourses = new ArrayList<>();
		enrolledCourses = new ArrayList<>();
		loadCoursesFromCSV(csvFilePath);
	}
	
	/**
	 *  Reads the course-1.csv file and populates the availableCourses list
	 */
	private void loadCoursesFromCSV(String filePath) {
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String line = br.readLine(); // Skip header row
			while ((line = br.readLine()) != null) {
				String[] values = line.split(",");
				if (values.length < 8) continue; // check for malformed lines
				
				String courseName = values[0].trim();
				String capacityStr = values[1].trim();
				String year = values[2].trim();
                String deliveryModeStr = values[3].trim();
                String dayOfLecture = values[4].trim();
                
                // Parse start time into LocalTime (to handle 17:30)
                String timeStr = values[5].trim();
                if (timeStr.length() == 4) { //e.g. 9:30 -> 09:30
                	timeStr = "0" + timeStr;
                }
                LocalTime timeOfLecture = LocalTime.parse(timeStr, DateTimeFormatter.ofPattern("HH:mm"));
                
                // Parse duration in hours into a Duration object
                double durationHoursDouble = Double.parseDouble(values[6].trim());
                Duration durationHour = Duration.ofMinutes((long) (durationHoursDouble * 60));
                
                int currentEnrolments = Integer.parseInt(values[7].trim());
                
                Course course;
                if (deliveryModeStr.equalsIgnoreCase("Face-to-face")) {
                	int capacity = Integer.parseInt(capacityStr);
                	course = new F2FCourse(courseName, year, Course.DeliveryMode.FACE_TO_FACE, dayOfLecture, timeOfLecture, durationHour, capacity, currentEnrolments);
                } else {
                	// Online course has "N/A" capacity, represented as -1
                	course = new OnlineCourse(courseName, year, Course.DeliveryMode.ONLINE, dayOfLecture, timeOfLecture, durationHour, -1, currentEnrolments);
                }
                availableCourses.add(course);
			}
		} catch (IOException e) {
			System.out.println("Error reading course file: " + e.getMessage());
		}
	}
	
	/**
	 * Searches for courses by a case-insensitive keyword
	 */
	public List<Course> searchCourses(String keyword) {
		List<Course> matches = new ArrayList<>();
		for (Course c : availableCourses) {
			if (c.getCourseName().toLowerCase().contains(keyword.toLowerCase())) {
				matches.add(c);
			}
		}
		return matches;
	}
	/**
	 * Handles course enrolment rules. e.g. capacity, time overlap and already enrolled
	 */
	public boolean enrolCourse(Course course) {
        // 1. Prevent duplicate enrolment
        if (enrolledCourses.contains(course)) {
            System.out.println("You are already enrolled in this course.");
            return false;
        }

        // 2. Check capacity for Face-to-Face courses
        if (!course.canEnrol()) {
                System.out.println("Sorry. This course has reached its maximum capacity.");
                return false;
            
        }

        // 3. Check time overlap with already enrolled courses
        for (Course enrolled : enrolledCourses) {
            if (enrolled.getDayOfLecture().equalsIgnoreCase(course.getDayOfLecture())) {
                LocalTime start1 = enrolled.getTimeOfLecture();
                LocalTime end1 = start1.plus(enrolled.getDurationHour());
                
                LocalTime start2 = course.getTimeOfLecture();
                LocalTime end2 = start2.plus(course.getDurationHour());

                // Overlap condition: start1 < end2 AND startB < end1
                if (start1.isBefore(end2) && start2.isBefore(end1)) {
                    System.out.println("You cannot enrol in " + course.getCourseName() + 
                                       " because it conflicts with " + enrolled.getCourseName() + ".");
                    return false;
                }
            }
        }

        // If all checks pass, add to list
        enrolledCourses.add(course);
        course.setCurrentEnrolments(course.getCurrentEnrolments() + 1);
        return true;
    }
	/**
	 * Displays all courses enrolled and formats into readable text
	 */
	public void showEnrolledCourses() {
		if (enrolledCourses.isEmpty()) {
			System.out.println("You don't have any courses enrolled.");
		} else {
			int index = 1;
			for (Course c : enrolledCourses) {
				LocalTime startTimeObj = c.getTimeOfLecture();
				LocalTime endTimeObj = startTimeObj.plus(c.getDurationHour());
				// Format delivery mode
				String deliveryMode = (c.getDeliveryMode() == Course.DeliveryMode.FACE_TO_FACE)
						? "Face-to-face"
						: "Online";
				// Format day name (Wednesday -> Wed)
				String day = c.getDayOfLecture();
				if (day != null && day.length() >= 3) {
					day = day.substring(0, 1).toUpperCase() + day.substring(1, 3).toLowerCase();
				// Format time
				String startTimeStr = startTimeObj.format(DateTimeFormatter.ofPattern("HH:mm"));
				String endTimeStr = endTimeObj.format(DateTimeFormatter.ofPattern("HH:mm"));
				
				System.out.printf("%d) %-22s %-14s %s %s-%s%n", index++, c.getCourseName(), deliveryMode, day, startTimeStr, endTimeStr);
				}
			}
		}
	}
	
	public boolean withdrawCourse(Course course) {
		if (enrolledCourses.contains(course)) {
			enrolledCourses.remove(course);
			course.setCurrentEnrolments(course.getCurrentEnrolments() - 1);
			return true;
		}
		return false;
	}
	
	

	
	
	
	
	
	
	
	public List<Course> getenrolledCourses() {
		return enrolledCourses;
	}
}
