package Level_4_Logic_and_Application;

import java.util.Scanner;

public class last_occurence_of_character {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = sc.nextLine();
		
		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);
		
		int inx = str.lastIndexOf(ch);
		
		if(inx == -1) {
			System.out.println("not found");
		} else {
			System.out.println(inx);
		}
		sc.close();

	}

}
