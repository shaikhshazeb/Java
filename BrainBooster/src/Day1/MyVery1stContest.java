package Day1;

import java.util.Scanner;

public class MyVery1stContest {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Total number of users: ");
		int N = sc.nextInt(); 
		
		System.out.print("User who didnt make any submission:  ");
		int A = sc.nextInt();
		
		System.out.print("User who made submissions but  couldn't solve any problem:  ");
		int B = sc.nextInt();
		
		System.out.print("Number of user who will get a rating: " + NoOfUsersGetRating(N,A) + "\n");
		System.out.print("Number of user who will get a rating geater than 1000 : " + NoOfUsersGetRatingGreaterthan1000(N,A,B));
		
		sc.close();

	}
	
	public static int NoOfUsersGetRating(int a , int b) {
		return a - b;
	}
	
	public static int NoOfUsersGetRatingGreaterthan1000(int a , int b , int c) {
		
		return NoOfUsersGetRating(a, b) - c;
	}
	

}
