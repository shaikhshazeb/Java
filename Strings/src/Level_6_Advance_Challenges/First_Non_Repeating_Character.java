package Level_6_Advance_Challenges;

import java.util.Scanner;

public class First_Non_Repeating_Character {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean found = false;
        // loop through each character
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // check if this character occurs only once
            if (str.indexOf(ch) == str.lastIndexOf(ch)) {
                System.out.println("First non-repeating character: " + ch);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non‑repeating character found");
        }

        sc.close();
    }
}