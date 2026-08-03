package s3785382_FPAssignment1;

import java.util.Scanner;


/**
 * The Timetable class provides he functionality needed to enroll, withdraw and view courses.
 */
public class Timetable {
	private String name;
	private static String banner = new String(new char[75]).replace('\u0000', '-');
	
	public Timetable(String name) {
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	

	/**
	 * The method to operate the timetable
	 */
    public void run() {
    	boolean exit = false;
    	do {
			printMenu(this.getName());
			
			String stringInput = readUserInput();
			
			// Check the user input and continue with the next iteration
			// if no input is provided
			if (stringInput.isEmpty()) {
				System.out.println("Please select a valid menu option.");
				continue;
			}

			char input = stringInput.charAt(0);
			
			switch (input) {
				case '1':
					this.enroll();
					break;
				case '2':
					this.show();
					break;
				case '3':
					this.withdraw();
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
     * The utility method to print menu options.
     */
	public static void printMenu(String name){
		System.out.println("\n" + "Welcome to " + name + "!");
		System.out.println(banner + "\n> Select from main menu\n" + banner);
		System.out.printf("   %s%n", "1) Search by keyword to enroll");
		System.out.printf("   %s%n", "2) Show my enrolled courses");
		System.out.printf("   %s%n", "3) Withdraw from a course");
		System.out.printf("   %s%n", "4) Exit");
		System.out.print("Please select: ");
	}
	
	/**
     * The utility method to read user input.
     */
    public static String readUserInput() {
	    Scanner sc = new Scanner(System.in);
	    return sc.nextLine();
	}
    
    /**
     * The method to search and enroll.
     */
    public void enroll() {
    	System.out.println("Please provide a brand: ");
    	// Read user input
    	System.out.println(banner + "\n> Select from matching list\n" + banner);
    	// Course.showList(keyword);
    	System.out.print("Please select: ");
    	// Execute Course.enroll(course);

    }
    
    /**
     * The method to show enrolled courses.
     */
    public void show() {
    	System.out.println(banner + "\nYou have enrolled into the following course(s):\n" + banner);
    	// Execute Course.showEnrolled();
    }
    
    /**
     * The method to withdraw from a course
     */
    public void withdraw() {
    	System.out.println(banner + "\nPlease choose a course to withdraw:\n" + banner);
    	// Execute Course.showEnrolled();
    	System.out.print("Please select: ");
    	// Execute Course.withdraw(course);
    }
	
	

}
