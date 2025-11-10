package String_Manipulation_Level_3;

import java.util.Scanner;

public class Extract_Digit_From_Strings {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		System.out.print("Extracted Digits: ");
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			
			if(Character.isDigit(ch)) {
				System.out.print(ch);
			}
		}
		sc.close();
	}

}
