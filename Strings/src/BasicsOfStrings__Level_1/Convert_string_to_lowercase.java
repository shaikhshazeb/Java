package BasicsOfStrings__Level_1;

import java.util.Scanner;

public class Convert_string_to_lowercase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		System.out.println("Lowercase: " + str.toLowerCase());
		sc.close();

	}

}
