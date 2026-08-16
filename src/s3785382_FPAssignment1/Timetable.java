package s3785382_FPAssignment1;

import java.util.List;
import java.util.Scanner;


/**
 * The Timetable class provides he functionality needed to enroll,
 * withdraw and view courses.
 * 
 * @author Danial Gibson
 * @version 1.0
 */


public class Timetable {
	private String name;
	private CourseManager courseManager;
	private static String banner = new String(new char[75]).replace('\u0000', '-');
	
	public Timetable(String name) {
		this.name = name;
		// Initialise the manager and load courses from CSV
		this.courseManager = new CourseManager("resources/course-1.csv");
	}
	
	public String getName() {
		return this.name;
	}
	
	/**
	 * The method to operate the timetable
	 */
    public void run() {
    	boolean exit = false;
    	Scanner sc = new Scanner(System.in);
    	do {
			printMenu(this.getName());
			
			String choice = sc.nextLine();
			
			// Check the user input and continue with the next iteration
			// if no input is provided
			if (choice.isEmpty()) {
				System.out.println("Please select a valid menu option.");
				continue;
			}

			char charChoice = choice.charAt(0);
			
			switch (charChoice) {
				case '1':
					this.enroll(sc);
					break;
				case '2':
					this.showEnrolled();
					break;
				case '3':
					this.withdraw(sc);
					break;
				case '4':
					exit = true;
					break;
				default:
					System.out.println("Please select a valid menu option.");
					break;
			}
		} while (!exit);
    }
    
	/**
     * The method to print menu options.
     */
	public static void printMenu(String name) {
		System.out.println("\n" + "Welcome to " + name + "!");
		System.out.println(banner + "\n> Select from main menu\n" + banner);
		System.out.printf("   %s%n", "1) Search by keyword to enroll");
		System.out.printf("   %s%n", "2) Show my enrolled courses");
		System.out.printf("   %s%n", "3) Withdraw from a course");
		System.out.printf("   %s%n", "4) Exit");
		System.out.print("Please select: ");
	}
    
    /**
     * The method to search and enroll.
     */
    public void enroll(Scanner sc) {
    	System.out.print("Please enter search keyword: ");
    	String keyword = sc.nextLine();
    	
    	List<Course> matches = courseManager.searchCourses(keyword);
    	
    	if (matches.isEmpty()) {
    		System.out.println("No courses found matching that keyword.");
    		return;
    	}
    	
    	System.out.println(banner + "\n Select from matching list\n" + banner);
    	for (int i = 0; i < matches.size(); i++) {
    		System.out.println((i + 1) + ") " + matches.get(i).getCourseName());
    	}
    	System.out.println((matches.size() + 1) + ") Go to main menu");
    	System.out.print("Please select: ");
    	
    	int choice;
    	try {
    		choice = Integer.parseInt(sc.nextLine());
    	} catch (NumberFormatException e) {
    		System.out.println("Invalid selection.");
    		return;
    	}
    	
    	if (choice > 0 && choice <= matches.size()) {
    		Course selectedCourse = matches.get(choice - 1);
    		boolean success = courseManager.enrolCourse(selectedCourse);
    		if (success) {
    			System.out.println("You have enrolled in the course " + selectedCourse.getCourseName() + "!");
    		}
    	}
    }
    
    /**
     * The method to show enrolled courses.
     */
    public void showEnrolled() {
    	System.out.println(banner + "\nYou have enrolled into the following course(s):\n" + banner);
    	courseManager.showEnrolledCourses();
    }
    
    /**
     * The method to withdraw from a course
     */
    public void withdraw(Scanner sc) {
    	System.out.println(banner + "\nPlease choose a course to withdraw:\n" + banner);
    	
    	List<Course> enrolled = courseManager.getenrolledCourses();
    	
    	if (enrolled.isEmpty()) {
    		System.out.println("You don't have any courses enrolled to withdraw from.");
    		return;
    	}
    	
    	// Display formatted list of enrolled courses
    	courseManager.showEnrolledCourses();
    	System.out.print("Please select: ");
    	
    	int choice;
    	try {
    		choice = Integer.parseInt(sc.nextLine());
    	} catch (NumberFormatException e) {
    		System.out.println("Invalid selection. Please enter a valid number.");
    		return;
    	}
    	
    	if (choice > 0 && choice <= enrolled.size()) {
    		Course selectedCourse = enrolled.get(choice - 1);
    		boolean success = courseManager.withdrawCourse(selectedCourse);
    		
    		if (success) {
    			System.out.println("You have withdrawn from " + selectedCourse.getCourseName() + "!");
    		} else {
    			System.out.println("Invalid choice selection.");
    		}
    	}
    }
    
    
    
    
}
