package Day1;

import java.util.Scanner;

public class Two_String_In_OneLine {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first name: ");
		String s1 = sc.next();
		sc.nextLine();
		System.out.print("Enter last name: ");
		String s2 = sc.nextLine();
		
		System.out.println("Hello " + s1 + " " + s2);
		
		sc.close();
	}

}
