package s3785382_FPAssignment1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CourseManager {
	private List<Course> availableCourses;
	private List<Course> enroledCourses;
	
	public CourseManager(String csvFilePath) {
		availableCourses = new ArrayList<>();
		enroledCourses = new ArrayList<>();
		loadCoursesFromCSV(csvFilePath);
	}
	
	/**
	 *  Reads the courses.csv file and populates the availableCourses list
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
                double timeOfLecture = Double.parseDouble(values[5].trim());
                int durationHour = Integer.parseInt(values[6].trim());
                int currentEnrolments = Integer.parseInt(values[7].trim());
                
                Course course;
                if (deliveryModeStr.equalsIgnoreCase("Face-to-face")) {
                	int capacity = Integer.parseInt(capacityStr);
                	course = new OnlineCourse(courseName, year, Course.DeliveryMode.FACE_TO_FACE, dayOfLecture, timeOfLecture, durationHour, capacity, currentEnrolments);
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
	
	public boolean enrolCourse(Course course) {
        // 1. Prevent duplicate enrolment
        if (enroledCourses.contains(course)) {
            System.out.println("You are already enroled in this course.");
            return false;
        }

        // 2. Check capacity for Face-to-Face courses
        if (course.getDeliveryMode() == Course.DeliveryMode.FACE_TO_FACE) {
            if (course.getCurrentEnrolments() >= course.getCapacity()) {
                System.out.println("Sorry. This course has reached its maximum capacity.");
                return false;
            }
        }

        // 3. Check time overlap with already enroled courses
        for (Course enroled : enroledCourses) {
            if (enroled.getDayOfLecture().equalsIgnoreCase(course.getDayOfLecture())) {
                double start1 = enroled.getTimeOfLecture();
                double end1 = start1 + enroled.getDurationHour();
                double start2 = course.getTimeOfLecture();
                double end2 = start2 + course.getDurationHour();

                // Check overlap condition
                if (Math.max(start1, start2) < Math.min(end1, end2)) {
                    System.out.println("You cannot enrol in " + course.getCourseName() + 
                                       " because it conflicts with " + enroled.getCourseName() + ".");
                    return false;
                }
            }
        }

        // If all checks pass, add to list
        enroledCourses.add(course);
        course.setCurrentEnrolments(course.getCurrentEnrolments() + 1);
        return true;
    }
	
	
	
	public List<Course> getenroledCourses() {
		return enroledCourses;
	}
	
	public void withdraw() {
		
	}
	
	

	

	



}
