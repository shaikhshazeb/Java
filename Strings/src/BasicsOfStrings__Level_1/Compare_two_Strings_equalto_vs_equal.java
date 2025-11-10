package BasicsOfStrings__Level_1;

import java.util.Scanner;

public class Compare_two_Strings_equalto_vs_equal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String 1: ");
		String str1 = sc.nextLine();
		
		System.out.print("Enter a String 2: ");
		String str2 = sc.nextLine();
		
		System.out.println("Using \'==\': " + (str1 == str2));
		
		System.out.println("Using \'equals()\': " + (str1.equals(str2)));
		sc.close();


	}

}
