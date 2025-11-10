package String_Traversing_and_Counting_Level_2;

import java.util.Scanner;

public class Count_Spaces_In_A_String {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		int count = 0;
		for(int i = 0; i < str.length(); i++) {
			if(str.charAt(i) == ' ') {
				count++;
			}
		}
		System.out.println("Total number of space: " + count);
		sc.close();
	}

}
