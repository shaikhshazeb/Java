package Arrays;

import java.util.Scanner;

public class Sum_Of_Odd_index {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("enter the element of an array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		int sum = 0;
		for(int i = 0; i < arr.length; i++) {
			if(i % 2 != 0 && i > 0) {
				sum += arr[i];
			}
		}
		System.out.println("Sum of all elements: " + sum);
		sc.close();
	}

}
