package Spiral;

public class SpiralNumber {

	public static void main(String[] args) {
		int n = 1;
		for(int i = 1; i <= 3; i++) {
			for(int j = 1; j <= 3; j++) {
				if(i == 1 || j == 3 ) {
				System.out.print(n + " ");
				n++;
				} else {
					System.out.print("  ");
				}
				
			}
			System.out.println();
		}

	}

}
