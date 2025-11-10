package Level_5_StringBuilder_StringBuffer_formatting;

import java.util.Scanner;

public class Print_formatted_output_using_String_format {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter age: ");
		int age = sc.nextInt();
		
		System.out.println("Enter percentage: ");
		double percentage = sc.nextDouble();
		
		
		String format = String.format("name: %s%nAge: %d%npercentage: %.2f",name,age,percentage);
		System.out.println(format);
		sc.close();
	}

}
