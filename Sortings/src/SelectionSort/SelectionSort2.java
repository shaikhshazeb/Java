package SelectionSort;

import java.util.Scanner;

public class SelectionSort2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of an array: ");
		int size = sc.nextInt();
		
		int arr[] = new int[size];
		System.out.println("Enter the element of an array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}

		for(int pass = 0; pass < arr.length; pass++) {
			int min = pass;
			for(int j = pass+1; j < arr.length; j++) {
				
				if(arr[min] > arr [j]) {
					min = j;
				}
			}
			
			int temp = arr[min];
			arr[min] = arr[pass];
			arr[pass] = temp;
		}
		System.out.print("Sorted array list: ");
		for(int no : arr) {
			System.out.print(no + " ");
		}
		sc.close();
	}

}
