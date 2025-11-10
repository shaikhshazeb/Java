package Level_5_StringBuilder_StringBuffer_formatting;

import java.util.Scanner;

public class Delete_part_text_with_delete {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		
		System.out.println("start: ");
		int start = sc.nextInt();
		
		System.out.println("end: ");
		int end = sc.nextInt();
		StringBuilder sb = new StringBuilder(str);
		
		
		System.out.println("final string: " + sb.delete(start, end));
		sc.close();

	}

}
