package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("enter the element of an array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int revArr[] = new int[size];
		System.out.println("Reverse Array: ");
		int j = arr.length-1;
		for(int i = 0; i < arr.length; i++) {
			
				revArr[j] = arr[i];
				j--;
			}
		System.out.println(Arrays.toString(revArr));
		sc.close();
		}
		
	}

