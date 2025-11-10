package Day1;

import java.util.Scanner;

public class FindAbsoluteDifference {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter 1st no: ");
		int n1 = sc.nextInt(); 
		
		System.out.print("Enter 2nd no: ");
		int n2 = sc.nextInt();
		
		System.out.print("Absolute Differnce is: " + Math.abs(findAbsDiffernce(n1, n2))); 
		sc.close();
	}
	public static int findSum(int a , int b) {
		return a + b;
	}
	
	public static int findProduct(int a , int b) {
		return a * b;
	}
	
	public static int findAbsDiffernce(int a , int b) {
		
		return findSum(a, b) - findProduct(a, b);
	}

}
