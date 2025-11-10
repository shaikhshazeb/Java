package Day1;

import java.util.Scanner;

public class AreaOfRectangle {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter length of Rectangle: ");
		double lenght = sc.nextDouble();
		
		System.out.print("Enter Width of Rectangle: ");
		double width = sc.nextDouble();
		
		double res = calculateRectangleArea(lenght, width);
		System.out.print("Area of rectangle: ");
		System.out.printf("%.2f",res);
		
		sc.close();

	}
	
	public static double calculateRectangleArea(double a , double b) {
		return a  * b;
	}

}
