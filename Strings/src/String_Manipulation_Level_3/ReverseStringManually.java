package String_Manipulation_Level_3;

import java.util.Scanner;

public class ReverseStringManually {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		String revStr = "";
		
		for(int i = 0; i < str.length(); i++) {
			revStr = str.charAt(i) + revStr;
		}
		System.out.println(revStr);
		sc.close();
	}

}
