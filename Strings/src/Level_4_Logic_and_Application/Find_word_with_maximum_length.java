package Level_4_Logic_and_Application;

import java.util.Scanner;

public class Find_word_with_maximum_length {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String st = sc.nextLine();

        String[] arr = st.split(" ");  // split by spaces
        String longestWord = "";
        int maxLength = 0;

        for (String word : arr) {
            if (word.length() > maxLength) {
                maxLength = word.length();
                longestWord = word;
            }
        }

        System.out.println("Longest word: " + longestWord);
        System.out.println("Length: " + maxLength);

        sc.close();
    }
}