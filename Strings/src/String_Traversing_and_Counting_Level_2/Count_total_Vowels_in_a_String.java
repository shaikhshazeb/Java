package String_Traversing_and_Counting_Level_2;

import java.util.Scanner;

public class Count_total_Vowels_in_a_String {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		char charArray[] = str.toCharArray();
		char ch[] = {'a','e','i','o','u','A','E','I','O','U'};
		
		int count = 0;
		for(int i = 0; i < str.length(); i++) {
//			System.out.println(charArray[i] + " ");
			for(char val: ch) {
			if(charArray[i] == val) {
				count++;
			}
			}
		}
		System.out.println("Total vowel is: " + count);
		sc.close();
	}

}
