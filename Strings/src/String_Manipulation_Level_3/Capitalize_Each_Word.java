package String_Manipulation_Level_3;

import java.util.Scanner;

public class Capitalize_Each_Word {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // if it's the first character OR the character after a space
            if (i == 0 || str.charAt(i - 1) == ' ') {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(Character.toLowerCase(ch)); // optional: makes rest lowercase
            }
        }

        System.out.println("Capitalized String: " + result.toString());
        sc.close();
    }
}