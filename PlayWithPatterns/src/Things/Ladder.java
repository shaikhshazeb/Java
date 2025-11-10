package Things;

import java.util.Scanner;

public class Ladder {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		
		for(int i = 1; i <= n; i++) {
			ladder(n);
		}
		next(n);
		sc.close();
	}
	
	public static void ladder(int a) {
		for(int i = 1; i <= a; i++) {
			for(int j = 1; j <= a; j++) {
				if(j == 1 || i == 3 || j == a) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	
	public static void next(int a) {
		for(int i = 1; i <= 2; i++) {
			for(int j = 1; j <= a; j++) {
				if(j == 1 || j == a) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
		
	}
}
