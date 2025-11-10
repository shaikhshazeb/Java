package Reverse_String_Ways;

import java.util.Scanner;

public class Using_Array {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		char arr[] = str.toCharArray();
		
		char revArr[] = new char[arr.length];
		
		int j = revArr.length-1;
		for(int i = 0; i < arr.length; i++) {
			revArr[j] = arr[i];
			j--;
		}
		
		String st = new String(revArr);
		System.out.println("Reverse String is: " + st);
		sc.close();
	}

}
