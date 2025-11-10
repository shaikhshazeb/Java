package String_Manipulation_Level_3;


import java.util.Arrays;
import java.util.Scanner;

public class Anagram_Strings {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a first String: ");
		String str1 = sc.nextLine();
		
		System.out.print("Enter a second String: ");
		String str2 = sc.nextLine();
		
		char arr[] = str1.toCharArray();
		char arr2[] = str2.toCharArray();
		
		Arrays.sort(arr);
		Arrays.sort(arr2);
		
		String sortedString = new String(arr);
		String sortedString2 = new String(arr2);
		
		if(sortedString.equals(sortedString2)) {
			System.out.println("Anagram");
		} else {
			System.out.println("Not an anagram");
		}
		sc.close();
	}

}
