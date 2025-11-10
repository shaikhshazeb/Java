package String_Manipulation_Level_3;

import java.util.Scanner;

public class Find_substring_of_given_range {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		
		System.out.print("Enter start index: ");
		int inx1 = sc.nextInt();
		
		System.out.print("Enter ending index: ");
		int inx2 = sc.nextInt();
		
		String res = str.substring(inx1, inx2);
		
		System.out.println(res);
		sc.close();

	}

}
