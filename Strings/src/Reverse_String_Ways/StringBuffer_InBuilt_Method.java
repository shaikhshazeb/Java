package Reverse_String_Ways;

import java.util.Scanner;

public class StringBuffer_InBuilt_Method {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		StringBuffer sb = new StringBuffer(str);
		
		//              OR 
		
		String rev = new StringBuffer(str).reverse().toString();
		System.out.println(rev);
		
		System.out.println("Reverse String is: " + sb.reverse());
		sc.close();
	}

}
