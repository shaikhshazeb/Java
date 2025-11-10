package String_Manipulation_Level_3;

import java.util.Scanner;

public class Rotation_Manipulation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a  String: ");
		String str = sc.nextLine();
		System.out.print("Enter a  position: ");
		int noOfPost = sc.nextInt();
		System.out.print("Enter a  direction: ");
		String direction = sc.next();
	
		if(direction.equals("left")) {
			System.out.println(str.substring(noOfPost)+str.substring(0,noOfPost));	
		} else if(direction.equals("right")) {
			System.out.println(str.substring(str.length()-noOfPost) + str.substring(0,str.length()-noOfPost));
		} else {
			System.out.println("Invalid");
		}
		sc.close();
	}

}
