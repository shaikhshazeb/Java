package Array;

import java.util.Arrays;
import java.util.Scanner;

public class CombineAndFindAverage {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of arr 1 :");
		int size = sc.nextInt();
		
		int arr1[] = new int[size];
		
		int arr2[] = new int[size];
		
		System.out.println("Enter the element of  arr 1 :");
		for(int i = 0; i < arr1.length; i++) {
			arr1[i] = sc.nextInt();
		}
		
		System.out.println("Enter the element of  arr 2 :");
		for(int i = 0; i < arr2.length; i++) {
			arr2[i] = sc.nextInt();
		}
		
		int combArr[] = new int[arr1.length+arr2.length];
		for(int i = 0; i < arr1.length; i++) {
			combArr[i] = arr1[i];
		}
		
		for(int i = 0; i < arr2.length; i++) {
			combArr[arr1.length + i] = arr2[i];
		}
		
		 System.out.println("\nCombined Array: " + Arrays.toString(combArr));
		 
		 int sum = 0;
		 for(int val: combArr) {
			 sum += val;
		 }
		 double avg = sum / combArr.length;
		 System.out.println("Average of all elements: " + avg);
		 sc.close();
	}

}
