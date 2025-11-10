package Oct_19_2025;

public class IncrementOprt {

	public static void main(String[] args) {
		int a = 5;
		int b = a++ + ++a - a++ + --a + a-- + a++;
		System.out.print("a: " + a + " " + " b: " + b);

	}

}
