package Day1;

import java.util.Scanner;

public class Bro_and_Brain_Speed {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("x bit : ");
		int x = sc.nextInt(); 
		
		System.out.print("y bit :  ");
		int y = sc.nextInt();
		
		if(x < y) {
			System.out.println("Yes");
		} else {
			System.out.println("No");
		}
		sc.close();


	}

}
