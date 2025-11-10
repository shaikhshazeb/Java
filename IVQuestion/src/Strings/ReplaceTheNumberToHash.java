package Strings;

import java.util.Scanner;

public class ReplaceTheNumberToHash {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		String replace = str.replaceAll("[0-9]", "#");
		System.out.print("Replace number to Hash Tag: " + replace);
		sc.close();

	}

}
