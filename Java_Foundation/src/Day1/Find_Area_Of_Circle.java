package Day1;

import java.util.Scanner;

public class Find_Area_Of_Circle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter radius: ");
		int radius = sc.nextInt();
		
		System.out.print("Area of the circle: " + AOC(radius));
		sc.close();
	}
	
	public static double AOC(double r) {
		double pi = 3.14;
		return pi * r * r;
	}
	

}