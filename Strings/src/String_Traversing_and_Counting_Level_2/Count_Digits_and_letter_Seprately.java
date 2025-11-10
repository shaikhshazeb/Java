
package String_Traversing_and_Counting_Level_2;

import java.util.Scanner;

public class Count_Digits_and_letter_Seprately {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		int letCount = 0;
		int charCount = 0;
		
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if(Character.isLetter(ch)) {
			   charCount++;
			} 
			if(Character.isDigit(ch)) {
				letCount++;
			}
		}
		System.out.println("letters: " + letCount);
		System.out.println("Character: " + charCount);
		sc.close();

	}

}
