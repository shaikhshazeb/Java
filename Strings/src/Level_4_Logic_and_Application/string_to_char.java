package Level_4_Logic_and_Application;

import java.util.Scanner;

public class string_to_char {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = sc.nextLine();
		
		char arr[] = str.toCharArray();
		
		for(char x: arr) {
			System.out.println(x);
		}
		sc.close();

	}

}
