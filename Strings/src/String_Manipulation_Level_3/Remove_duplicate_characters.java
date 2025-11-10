package String_Manipulation_Level_3;

import java.util.Scanner;

public class Remove_duplicate_characters {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		String res = "";
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			
			if(res.indexOf(ch) == -1) {
				res = res + ch;
			} 
			
		
		}
		System.out.print(res + " ");
		sc.close();
	}

}
