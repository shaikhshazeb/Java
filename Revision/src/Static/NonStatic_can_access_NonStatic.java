package Static;

public class NonStatic_can_access_NonStatic {
// Non static block and non-static method can access only non-static variable
	
	int a;
	
	{
		a = 10;
		System.out.println(a);
	}
	public void m1() {
		System.out.println("Non static");
	}
	public static void main(String[] args) {
		NonStatic_can_access_NonStatic n = new NonStatic_can_access_NonStatic();
		n.m1();
	}

}
