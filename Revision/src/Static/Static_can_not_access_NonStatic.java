package Static;

public class Static_can_not_access_NonStatic {
	//  static block and static method can not access non-static variable
	int a;
	static {
//		a = 20;
//		System.out.println(a);
	}
	static void m3() {
//		a = 20;
//		System.out.println(a);
	}
	public static void main(String[] args) {
		m3();
	}

}
