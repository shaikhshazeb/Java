package Level_4_Logic_and_Application;

import java.util.Arrays;
import java.util.Scanner;

public class anagrams {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string 1: ");
		String str1 = sc.nextLine();
		
		System.out.print("Enter a string 2: ");
		String str2 = sc.nextLine();
		
		char arr1[] = str1.toCharArray(); 
		char arr2[] = str2.toCharArray(); 
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		String sort1 = new String(arr1);
		String sort2 = new String(arr2);
		
		if(sort1.equals(sort2)) {
			System.out.println("Anagram");
		} else {
			System.out.println("Not");
		}
		sc.close();
	}

}
