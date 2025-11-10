package Recursion;

public class One_to_N {

	public static void main(String[] args) {
		
		int n = 5;
		
		Print(n,1);

	}
	
	public static void Print(int a, int i) {
		if(a == 0) {
			return;
		}
		
		System.out.println(i);
		Print(a-1,i+1);
	}

}
