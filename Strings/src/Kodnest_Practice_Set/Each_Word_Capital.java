package Kodnest_Practice_Set;

import java.util.Scanner;

public class Each_Word_Capital {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();

		String[] arr = str.split(" ");
		str.toLowerCase();
		for(int i = 0; i < arr.length; i++) {
			char ch = str.charAt(0);
			if(str.indexOf(ch) == 0) {
			char up = (char)(ch-32);
			System.out.print(up);
			} 
				System.out.println(str.substring(i));
			
				
			
		}
		sc.close();
	}

}
