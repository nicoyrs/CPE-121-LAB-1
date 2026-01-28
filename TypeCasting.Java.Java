        public static void main(String[] args) {
		System.out.println("=== Type Casting Demonstration ===\n");
		
		// Implicit castibg (widening) - automatic
		int myInt = 150;
		double myDouble = myInt;
		System.out.println("Implicit Casting");
		System.out.println("int value: " + myInt);
		System.out.println("Converted to double: " + myDouble);
		
		//Explicit castibg (narrowing) - manual
		double originalDouble = 9.78;
		int convertedInt = (int) originalDouble;
		System.out.println("\nExplicit Casting: ");
		System.out.println("double value: " + originalDouble);
		System.out.println("Converted to int: " + convertedInt);
		
		//Practical example: calculating average
		int score1 = 85;
		int score2 = 90;
		int score3 = 78;
		
		//Without casting - integer division
		int avgWithoutCast = (score1 + score2 + score3)/ 3;
		
		//Without casting - accurate decimal result
		double avgWithCast = (double)(score1 + score2 + score3) /3;
		
		System.out.println("\nAverage Calculation: ");
		System.out.println("Scores: " + score1+ "," + score2 + "," +score3);
		System.out.println("Average (int division): " + avgWithoutCast);
		System.out.println("Average (with casting): " + avgWithCast);
		
	}
