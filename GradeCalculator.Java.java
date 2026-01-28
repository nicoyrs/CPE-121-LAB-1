import java.util.Scanner;
public class Calculator {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("=== Grade Calculator ===");
		System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();
        System.out.print("Enter Prelim score: ");
        int PrelimScore= scanner.nextInt();
        System.out.print("Enter Midterm score: ");
        int MidtermScore = scanner.nextInt();
        System.out.print("Enter Final score: ");
        int FinalScore = scanner.nextInt();
        
        System.out.println("\n=== Grade Report ===");
        System.out.printf("Prelim (30%%): %.1f%n", (double) PrelimScore);
        System.out.printf("Midterm (30%%): %.1f%n", (double) MidtermScore);
        System.out.printf("Final (40%%): %.1f%n", (double) FinalScore);
        
        System.out.println("---------------------------------");
      double Average = ((PrelimScore*0.3))+((MidtermScore*0.3))+((FinalScore*0.4));
       System.out.println("Weighted Average: " + Average);
       if(Average > 90) {
           System.out.println("Letter Grade: A");
           System.out.println("Remarks: Passed");
       } else if (Average > 80) {
       System.out.println("Letter Grade: B");
           System.out.println("Remarks: Passed");
       } else if (Average > 70) {
       System.out.println("Letter Grade: C");
           System.out.println("Remarks: Passed");
        } else if (Average > 60) {
       System.out.println("Letter Grade: D");
           System.out.println("Remarks: Passed");
        } else {
       System.out.println("Letter Grade: F");
           System.out.println("Remarks: Failed");
	}
}
}