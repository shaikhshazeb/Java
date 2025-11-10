package BubbleSorting;

import java.util.Scanner;

public class Bubble2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the size of an array: ");
		int size = sc.nextInt();
		
		int arr[] = new int[size];
		
		System.out.print("Enter the element of an array: ");
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		for(int rounds = 1; rounds < arr.length; rounds++) {
			for(int j = 0; j < arr.length-rounds; j++) {
				
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		
		for(int x : arr) {
			System.out.print(x + " ");
		}
		
		sc.close();

	}

}
