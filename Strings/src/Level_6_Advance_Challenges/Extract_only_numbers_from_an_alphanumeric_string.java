package Level_6_Advance_Challenges;

import java.util.Scanner;

public class Extract_only_numbers_from_an_alphanumeric_string {

	public static void main(String[] args) {
		    Scanner sc = new Scanner(System.in);
	        System.out.print("Enter String: ");
	        String str = sc.nextLine();
	        
	        for(int i = 0; i < str.length(); i++) {
	        	char ch = str.charAt(i);
	        	
	        	if(Character.isDigit(ch)) {
	        		System.out.print(ch);
	        	} 
	        }
	        sc.close();
	}

}
