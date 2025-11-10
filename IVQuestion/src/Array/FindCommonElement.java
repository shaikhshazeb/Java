package Array;

import java.util.Scanner;

public class FindCommonElement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size: ");
        int size = sc.nextInt();

        int arr1[] = new int[size];
        System.out.println("Enter the elements of first array: ");
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }

        int arr2[] = new int[size];
        System.out.println("Enter the elements of second array: ");
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }

        System.out.print("Common Element: [ ");

        boolean firstPrinted = false; // to handle commas

        for (int i = 0; i < arr1.length; i++) {
            boolean found = false;
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }
            if (found) {
                // print comma with space except before first element
                if (firstPrinted) {
                    System.out.print(" , ");
                }
                System.out.print(arr1[i]);
                firstPrinted = true;
            }
        }

        System.out.print(" ]");

        sc.close();
    }
}
