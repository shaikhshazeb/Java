package String_Manipulation_Level_3;

import java.util.Scanner;

public class Remove_vowels {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		for(int i = 0; i < str.length(); i++) {
			char ch = str.toLowerCase().charAt(i);
			
			if(ch == 'a' || ch == 'i' || ch == 'e' || ch == 'o' || ch == 'u') {
				 continue; 
			} else {
			System.out.print(ch);
			}
		}
		sc.close();
	}

}
