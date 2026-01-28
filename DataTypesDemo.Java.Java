public class DataTypesDemo{
	public static void main(String[] args) {
		//integers types
		byte smallNumber = 100;
		short mediumNumber = 30000;
		int regularNumber = 1500000;
		long bigNumber = 9000000000L;
		
		// Floating-point types
		float price = 99.99f;
		double preciseValue = 3.14159265358979;
		
		// Character and Boolean
		char grade = 'A';
		boolean isPassed = true;
		
		//Display all values 
		System.out.println("=== Data Types Demonstration ===");
		System.out.println("byte value: " + smallNumber);
		System.out.println("short value: " + mediumNumber);
		System.out.println("int value: " + regularNumber);
		System.out.println("long value: "+ bigNumber);
		System.out.println("float value: " +price);
		System.out.println("double value: " + preciseValue);
		System.out.println("char value: " + grade);
		System.out.println("boolean value: " + isPassed);
	}
}
