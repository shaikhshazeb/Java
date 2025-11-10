package String_Manipulation_Level_3;

import java.util.Scanner;

public class Frequency_Of_character {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			int count = 0;
			
			if(str.indexOf(ch) != i) {
				continue;
			}
			
			for(int j = 0; j < str.length(); j++) {
				if(ch == str.charAt(j)) {
					count++;
				}
			}
			
			System.out.println(ch + ": " + count);
			
		}
		sc.close();
	}

}
