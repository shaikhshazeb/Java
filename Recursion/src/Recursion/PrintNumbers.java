package Recursion;

public class PrintNumbers {

	public static void main(String[] args) {
		
		PrintNumber(1);

	}

	public static void PrintNumber(int n) {
		
		if(n == 6) {
			return;
		}
		
		System.out.println(n);
		PrintNumber(n+1);
	}
}
