package Day1;

import java.util.Scanner;

public class PowerCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter base: ");
		int base = sc.nextInt();
		
		System.out.print("Enter exponent: ");
		int exponent = sc.nextInt();
		
		System.out.println(power(base, exponent));
		
		sc.close();
	}
	
	public static int power(int base, int exp) {
		int pow = 1;
		for(int i = 1; i <= exp; i++) { // 1 <= 3 // 2 <= 3 // 3 <= 3
			pow = pow * base; // 1 * 2 = 2 // 2 * 2 = 4 // 4 * 2 = 8
		}
		return pow;
	}
	

}
