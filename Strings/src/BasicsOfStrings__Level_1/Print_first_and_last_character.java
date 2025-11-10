package BasicsOfStrings__Level_1;

import java.util.Scanner;

public class Print_first_and_last_character {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		System.out.println("First character: " + str.charAt(0));
		System.out.println("Last character: " + str.charAt(str.length()-1));
		sc.close();

	}

}
