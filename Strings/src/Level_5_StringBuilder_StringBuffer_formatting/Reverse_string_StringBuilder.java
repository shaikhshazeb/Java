package Level_5_StringBuilder_StringBuffer_formatting;

import java.util.Scanner;

public class Reverse_string_StringBuilder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		
		StringBuilder sb = new StringBuilder(str);

		System.out.println("Reverse String: " + sb.reverse().toString());
		sc.close();
	}

}
