package Level_4_Logic_and_Application;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class swap_array_list {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a num: ");
		int n = sc.nextInt();
		ArrayList<String> al = new ArrayList<>();
		for(int i = 0; i < n; i++) {
			al.add(sc.next());
		}
		
		for(String x: al) {
			System.out.println(x);
		}
		
		Collections.swap(al, 0, 2);
		
		for(String x: al) {
			System.out.println(x);
		}
		
		sc.close();
	}

}
