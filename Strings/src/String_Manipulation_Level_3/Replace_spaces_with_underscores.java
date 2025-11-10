package String_Manipulation_Level_3;

import java.util.Scanner;

public class Replace_spaces_with_underscores {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		String replace = str.replaceAll(" ", "_");
		System.out.println(replace);
		sc.close();
	}

}
