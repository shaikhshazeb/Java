package String_Manipulation_Level_3;

import java.util.Scanner;

public class Reverse_using_StringBuilder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		StringBuilder sb = new StringBuilder(str);
		System.out.println(sb.reverse().toString());
		sc.close();
	}

}
