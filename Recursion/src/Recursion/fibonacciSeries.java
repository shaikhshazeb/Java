package Recursion;

public class fibonacciSeries {

	public static void main(String[] args) {
		
		int a = 0 , b = 1 , n = 5;
		PrintFib(a, b, n);

	}
	
	public static void PrintFib(int a , int b , int n) {
		
		if(n == 0) {
			return;
		}
		int c = a + b;
		System.out.println(c);
		a = b;
		b = c;
		PrintFib(a, b, n-1);
	}

}
