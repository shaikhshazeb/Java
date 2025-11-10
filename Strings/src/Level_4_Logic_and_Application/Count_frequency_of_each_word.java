package Level_4_Logic_and_Application;

import java.util.Scanner;

public class Count_frequency_of_each_word {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String st = sc.nextLine().toLowerCase();

        String[] arr = st.split(" ");

        for (int i = 0; i < arr.length; i++) {

            int count = 1; // word itself
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i].equals(arr[j])) {
                    count++;
                }
            }

            System.out.println(arr[i] + " : " + count);
        }

        sc.close();
    }
}