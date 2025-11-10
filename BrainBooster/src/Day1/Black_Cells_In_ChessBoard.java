package Day1;

import java.util.Scanner;

public class Black_Cells_In_ChessBoard {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n = sc.nextInt();
		
		if(n >= 2 && n <= 100) {
			if(n % 2 == 0) {
				int sqr = n * n;
				int noOfBlackCells = sqr / 2;
				System.out.println("Number of black cells in the n X n chessboard: " + noOfBlackCells);
			}
			else {
				System.out.print("please enter even numbers only");
			}
		} else {
			System.out.println("the number should be present between 2 to 100");
		}
		sc.close();

	}

}
