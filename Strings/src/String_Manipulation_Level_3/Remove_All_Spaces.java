package String_Manipulation_Level_3;

import java.util.Scanner;

public class Remove_All_Spaces {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		String res = str.replaceAll(" ", "");
		
		System.out.println("String remove spaces: " + res);
		sc.close();
	}

}
