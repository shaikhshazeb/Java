package BasicsOfStrings__Level_1;

import java.util.Scanner;

public class Concate_Strings {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String 1: ");
		String str1 = sc.nextLine();
		
		System.out.print("Enter a String 2: ");
		String str2 = sc.nextLine();
		
		System.out.println("Concatenated string: " + str1.concat(str2));
		sc.close();

	}

}
