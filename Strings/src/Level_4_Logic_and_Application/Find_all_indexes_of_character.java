package Level_4_Logic_and_Application;

import java.util.Scanner;

public class Find_all_indexes_of_character {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = sc.nextLine();
		
		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);

		for(int i = 0; i < str.length(); i++) {
			
			if(str.charAt(i) == ch)  
			{
				System.out.println(i);
			}
			
		}
		sc.close();

	}

}
