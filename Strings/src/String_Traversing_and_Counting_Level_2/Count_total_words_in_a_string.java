package String_Traversing_and_Counting_Level_2;

import java.util.Scanner;

public class Count_total_words_in_a_string {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		str = str.trim();
		String[] words = str.split(" +");

		System.out.println("counting words : " + words.length);
		sc.close();
	}

}
