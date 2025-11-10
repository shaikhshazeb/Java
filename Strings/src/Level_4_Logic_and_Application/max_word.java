package Level_4_Logic_and_Application;

import java.util.Scanner;

public class max_word {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		
		String[] arr = str.split(" ");
		String maxWord = "";
		int maxLength = Integer.MIN_VALUE;
		for(String word: arr) {
			if(word.length() > maxLength) { 
				maxLength = word.length(); 
				maxWord = word; 
			}
		}
		
		System.out.println("max word is: " + maxWord);
		sc.close();
	}

}
