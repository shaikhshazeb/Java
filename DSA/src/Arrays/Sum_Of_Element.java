package Arrays;

import java.util.Scanner;

public class Sum_Of_Element {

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
		for(int val: arr) {
			sum += val;
		}
		System.out.println("Sum of all elements: " + sum);
		sc.close();
	}

}
