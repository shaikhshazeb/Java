package Level_5_StringBuilder_StringBuffer_formatting;

import java.util.Scanner;

public class Insert_characters_in_middle_using_insert {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		
		System.out.println("Enter a insert string: ");
		String ins = sc.nextLine();
		
		System.out.println("at what position: ");
		int inx = sc.nextInt();
		StringBuilder sb = new StringBuilder(str);
		
		
		
		System.out.println("final string: " + sb.insert(inx, ins));
		sc.close();
	}

}
