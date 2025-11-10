package BasicsOfStrings__Level_1;

import java.util.Scanner;

public class Print_character_at_a_give_nindex {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		
		System.out.print("Enter a index: ");
		int inx = sc.nextInt();
		
		if(inx > 0 && inx <= str.length()-1) {
		System.out.println("Character at index " + inx + ": " + str.charAt(inx));
		} else {
			System.out.println(inx + "not found");
		}
		sc.close();

	}

}
