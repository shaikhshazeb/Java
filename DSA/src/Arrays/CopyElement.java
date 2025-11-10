package Arrays;

import java.util.Scanner;

public class CopyElement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size: ");
		int size = sc.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("enter the element of an array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int newArr[] = new int[size];
		System.out.println("Copy element: ");
		int j = 0;
		for(int i = 0; i < arr.length; i++) {
			
				newArr[j] = arr[i];
				System.out.print(newArr[j] + " ");
				j++;
			}
		sc.close();
		}
		
	}

