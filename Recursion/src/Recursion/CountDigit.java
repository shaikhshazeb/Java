package Recursion;

import java.util.Scanner;

public class CountDigit {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number: ");
		long num = sc.nextLong();
		
		System.out.println(Count(num));
		sc.close();

	}
	
	public static int Count(long n) {
		
		if(n <= 0) {
			return 0;
		}
		
		return 1+Count(n/10);
	}
	

}
