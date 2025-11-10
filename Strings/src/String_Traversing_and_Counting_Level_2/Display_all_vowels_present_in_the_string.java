package String_Traversing_and_Counting_Level_2;

import java.util.Scanner;

public class Display_all_vowels_present_in_the_string {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		System.out.println("vowels : ");
		for(int i = 0; i < str.length(); i++) {
			char ch = str.toLowerCase().charAt(i);
			
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' ||ch == 'u') {
				System.out.print(ch + " ");
			}
		}
		sc.close();
	}

}
