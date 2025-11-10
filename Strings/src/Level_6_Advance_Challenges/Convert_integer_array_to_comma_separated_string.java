package Level_6_Advance_Challenges;

import java.util.Arrays;
import java.util.Scanner;

public class Convert_integer_array_to_comma_separated_string {

	public static void main(String[] args) {
		    Scanner sc = new Scanner(System.in);
		    System.out.print("Enter the size: ");
		    int size = sc.nextInt();
	        int arr[] = new int[size]; 
	        
	        for(int i = 0; i < arr.length; i++) {
	        	arr[i] = sc.nextInt();
	        }
	         
	        System.out.println(Arrays.toString(arr).replaceAll("[\\[\\]]", ""));
	        sc.close();
	}

}
