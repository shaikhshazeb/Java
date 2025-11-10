package BasicsOfStrings__Level_1;

import java.util.Scanner;

public class Print_string_length {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		System.out.println("The Length of the String is: " + str.length());
		sc.close();

	}

}
