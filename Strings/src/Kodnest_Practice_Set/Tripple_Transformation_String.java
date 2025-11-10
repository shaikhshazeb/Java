package Kodnest_Practice_Set;

import java.util.Scanner;

public class Tripple_Transformation_String {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first word: ");
		String w1 = sc.next();
		
		System.out.println("Enter second word: ");
		String w2 = sc.next();
		
		System.out.println("Enter third word: ");
		String w3 = sc.next();
		
		String nw1 = w1.replaceAll("[AEIOUaeiou]", "%");
		String nw2 = w2.replaceAll("[^AEIOUaeiou]", "#");
		String nw3 = w3.toUpperCase();
		
		String res = nw1+nw2+nw3;
		
		System.out.println(res);
		sc.close();

	}

}
