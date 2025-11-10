package Arrays;

import java.util.Scanner;

public class Array_Element_Found_Or_Not {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("enter the element of an array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.print("Enter the element to found: ");
		boolean isFound = false;
		int elFound = sc.nextInt();
		
		
		for(int x: arr) {
			if(elFound == x) {
				isFound = true;
				break;
			}
		}
		
		if(isFound) {
			System.out.println("found");
		} else {
			System.out.println("not found");
		}
		sc.close();

	}

}
