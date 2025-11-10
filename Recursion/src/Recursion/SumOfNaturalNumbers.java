package Recursion;

public class SumOfNaturalNumbers {

	public static void main(String[] args) {
		
		int i = 1;
		int n = 5;
		int sum = 0;
		sumOfNumbers(i , n , sum);
		
		
	}
	
	public static void sumOfNumbers(int i , int n, int sum) { // 2 , 5 , 1 --> 3 , 5 , 3 --> 4 , 5 , 6 --> 5 , 5 , 10
		
		if(i == n) { // 1 == 5 X --> 2 == 5 X --> 3 == 5 X --> 4 == 5 X --> 5 == 5 ./
			sum+= i; // 10 + 5 = 15
			System.out.println(sum); // 15
			return; // removing the sumOfNumbers methods line by line 
		}
		sum += i; // 1 -- > 1 + 2 = 3 --> 3 + 3 = 6 --> 6 + 4 = 10 -->
		sumOfNumbers(i+1,n,sum); // 2 , 5 , 1 --> 3 , 5 , 3 --> 4 , 5 , 6 --> 5 , 5 , 10
		
	}
	

}
