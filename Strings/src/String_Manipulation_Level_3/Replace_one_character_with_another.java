package String_Manipulation_Level_3;

import java.util.Scanner;

public class Replace_one_character_with_another {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		System.out.print("Enter a  charcater to replace: ");
		char oldChar = sc.next().charAt(0);
		
		System.out.print("Enter a  new character: ");
		char newChar = sc.next().charAt(0);
		
		String replace = str.replace(oldChar, newChar);
		System.out.println(replace);
		sc.close();

	}

}
