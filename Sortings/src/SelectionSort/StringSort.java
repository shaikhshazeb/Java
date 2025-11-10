package SelectionSort;

import java.util.Scanner;

public class StringSort {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of an array: ");
		int size = sc.nextInt();
		
		String arr []= new String[size];
		
		System.out.println("Enter the name of student: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextLine();
		}
		
		for(int i = 0; i < arr.length; i++) {
			
			int min = i;
			for(int j = i + 1; j < arr.length; j++) {
				
				if(arr[min].compareTo(arr[j]) > 0) {
					min = j;
				}
			}
			
			String temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;
			
		}
		
		for(String name : arr) {
			System.out.print(name + " ");
		}
		sc.close();
	}

}
