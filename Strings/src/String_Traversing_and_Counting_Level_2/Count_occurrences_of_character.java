package String_Traversing_and_Counting_Level_2;

import java.util.Scanner;

public class Count_occurrences_of_character {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		System.out.print("Enter a Character to search: ");
		char ch = sc.next().charAt(0);
		int count = 0;
		for(int i = 0; i < str.length(); i++) {
			if(str.charAt(i) == ch) {
				count++;
			}
		}
		System.out.println("count is: " + count);
		sc.close();
	}

}
