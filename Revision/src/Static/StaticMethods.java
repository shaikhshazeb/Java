package Static;

public class StaticMethods {
	
	int a;
	
	public static void m1() {
		StaticMethods n = new StaticMethods();
		n.a = 10;
		System.out.println(n.a);
	}
	public static void main(String[] args) {
		m1();
	}

}
