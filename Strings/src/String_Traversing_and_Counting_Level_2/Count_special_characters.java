package String_Traversing_and_Counting_Level_2;

import java.util.Scanner;

public class Count_special_characters {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		System.out.println("Speacial Character : ");
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if(!Character.isLetter(ch) && !Character.isDigit(ch) && !Character.isWhitespace(ch)) {
				System.out.print(ch + " ");
			}
		}
		sc.close();
	}

}
