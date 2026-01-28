import java.util.Scanner;
public class StudentInfo {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
        // Gather student information
        System.out.print("=== Student Information System ===\n");
        
        System.out.print("Enter student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine(); // Clear the buffer
        
        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();
        
        System.out.print("Enter course (e.g, CPE, ECE, ME): ");
        String course = scanner.nextLine();
        
        System.out.print("Enter year level (1-4): ");
        int yearLevel = scanner.nextInt();
        
        System.out.print("Enter GPA: ");
        double gpa = scanner.nextDouble();
        
        // Display formatted output
        System.out.println("\n === Student Record ===");
        System.out.println("ID Number: " + studentId);
        System.out.println("Name: " + fullName);
        System.out.println("Program: BS" + course);
        System.out.println("Year Level: " + yearLevel);
        System.out.println("GPA: " + gpa);
        
        // Determine academic standing
        if (gpa <= 1.75) {
        System.out.println("Status: Dean's Lister");
	}   else if (gpa <= 3.0) {
	    System.out.println("Status: Regular Standing");
	}  else  {
	    System.out.println("Status: Needs Improvement");
	}
	
	scanner.close();
	
	}
}