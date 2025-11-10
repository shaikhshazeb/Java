package String_Traversing_and_Counting_Level_2;

import java.util.Scanner;

public class Count_total_consonant_in_a_String {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		int count = 0;
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				
			} else {
				count++;
			}
		}
		System.out.println("Total consonants: " + count);
		sc.close();
	}

}
