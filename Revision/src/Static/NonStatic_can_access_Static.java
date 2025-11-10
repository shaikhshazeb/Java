package Static;

public class NonStatic_can_access_Static {
// Non static block and non-static method can access static variable
	static int a;
	{
		a = 10;
		System.out.println(a);
	}
	
	public void m2() {
		a = 20;
		System.out.println(a);
	}
	public static void main(String[] args) {
		NonStatic_can_access_Static n = new NonStatic_can_access_Static();
		n.m2();
	}

}
