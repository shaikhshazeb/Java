package Level_5_StringBuilder_StringBuffer_formatting;

import java.util.Scanner;

public class Append_multiple_strings_efficiently {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number of word: ");
		int n = sc.nextInt();
		StringBuilder sb = new StringBuilder();
		System.out.println("Enter a each word: ");
		for(int i = 0; i <= n; i++) {
			String str = sc.nextLine();
			sb.append(str);
			
		}
		System.out.println(sb.toString());
		sc.close();
	}

}
