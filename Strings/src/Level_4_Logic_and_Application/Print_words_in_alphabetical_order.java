package Level_4_Logic_and_Application;

import java.util.Arrays;
import java.util.Scanner;

public class Print_words_in_alphabetical_order {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = sc.nextLine();
		
		String [] arr = str.split(" ");
		
		Arrays.sort(arr);
		 
		for(String x: arr) {
			System.out.print(x + " ");
		}
		sc.close();

	}

}
