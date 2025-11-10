package Day1;

import java.util.Scanner;

public class Oneful_Pairs {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter 1st pair: ");
		int p1 = sc.nextInt(); 
		
		System.out.print("Enter 2nd pair: ");
		int p2 = sc.nextInt();
		
		isOnefulPair(p1, p2); 
		sc.close();

	}
	
	public static void isOnefulPair(int a , int b) {
		int res = (a + b) + (a * b);
		if(res == 111) {
			System.out.println(a  + ", " + b +  " is oneful pair");
		} else {
			System.out.println(a  + ", " + b +   " is not an oneful pair");
		}
	}

}
