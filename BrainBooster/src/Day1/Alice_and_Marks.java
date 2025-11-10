package Day1;

import java.util.Scanner;

public class Alice_and_Marks {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Alice's Marks: ");
		int x = sc.nextInt(); 
		
		System.out.print("Enter Bob's Marks:  ");
		int y = sc.nextInt();
		
		if(x >= 2 * y) {
			System.out.println("Alice is happy");
		} else {
			System.out.println("Alice is not happy");
		}
		sc.close();

	}

}
