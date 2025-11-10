package String_Manipulation_Level_3;

import java.util.Scanner;

public class Check_if_one_string_contains_another {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("main string: ");
		String str = sc.nextLine();
		
		System.out.print("Substring: ");
		String Substr = sc.nextLine();
		
		if(str.contains(Substr)) {
			System.out.println("Yes, the main string contains the substring.");
		} else {
			System.out.println("No, the main string contains the substring.");	
		}
		sc.close();
	}

}
