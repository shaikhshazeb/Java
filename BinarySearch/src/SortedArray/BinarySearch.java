package SortedArray;

import java.util.Scanner;

public class BinarySearch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size: ");
		int size = sc.nextInt();
		
		System.out.println("Please Enter the sorted array values");
		int arr[] = new int[size];
		
		for(int i = 0; i < arr.length; i++) {
			
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter the element you want to find: ");
		int element = sc.nextInt();
		
		int lowestIndex = 0;
		int highestIndex = arr.length-1;
		boolean found = false;
		while(lowestIndex <= highestIndex) {
			
			int middleIndex = (lowestIndex + highestIndex) / 2;
			
			if(arr[middleIndex] == element  ) {
				System.out.println("Element found at " + middleIndex + " Index Position");
				found = true;
				break;
			}
			
			if(arr[middleIndex] < element) {
				lowestIndex = middleIndex + 1;
			} else {
				highestIndex = middleIndex - 1;
			}
			
			if(!found) {
				System.out.println("Element not found");
			}
			sc.close();
		}

	}

}
