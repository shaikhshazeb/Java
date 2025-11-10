package Level_4_Logic_and_Application;

import java.util.Scanner;

public class Swap_first_and_last_words {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = sc.nextLine();
		
		String [] arr = str.split(" ");
		
		int j = arr.length-1;
		int i = 0;
			String temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
		
		for(String x: arr) {
			System.out.print(x + " ");
		}
		sc.close();
 
	}

}
