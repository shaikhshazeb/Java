package Static;

public class Static_can_access_Static {
// static block and static method can access only static variable
	
	static int a;
	
	static{
		a = 10;
		System.out.println(a);
	}
	public static void main(String[] args) {
		
		a = 20;
		System.out.println(a);
	}

}
