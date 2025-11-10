package BasicsOfStrings__Level_1;

import java.util.Scanner;

public class Remove_Leading_and_Trailing {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		System.out.println("Trimmed string: " + str.trim());
		sc.close();

	}

}
