package Recursion;

public class FactorialOfNumber {

	public static void main(String[] args) {
		
		int n = 5;
		int res = PrintFact(n);  // 5
		System.out.println("Factorial is: " + res); // 120

	} 
	
	public static int PrintFact(int n) { // 5
		
		if (n == 0 || n == 1) {
			
            return 1;
        }
		
		
		int fact_form = PrintFact(n-1);  // 4 // 3 // 2 // 1
		int fact = n * fact_form; // 5 * 4 = 20 // 3 * 20 = 60 // 2 * 60 = 120 // 1 * 120 = 120
		return fact; // 20 // 60 // 120 // 120
	}
	

}
