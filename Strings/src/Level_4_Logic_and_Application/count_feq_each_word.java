package Level_4_Logic_and_Application;

import java.util.Scanner;

public class count_feq_each_word {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String str = sc.nextLine();
		
		String[] arr = str.split(" ");
		boolean [] visit = new boolean[arr.length];
		for(int i = 0; i < arr.length; i++) {
			if(visit[i]) {
				continue;
			}
			int count = 1;
			for(int j = i + 1; j < arr.length; j++) {
				
				if(arr[i].equals(arr[j])) {
					count++;
					visit[j] = true;
				}
			}
			System.out.println(arr[i] + " : " + count);
		}
		sc.close();

	}

}
