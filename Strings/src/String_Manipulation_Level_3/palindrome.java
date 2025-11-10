	package String_Manipulation_Level_3;
	
	import java.util.Scanner;
	
	public class palindrome {
	
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter a  String: ");
			String str = sc.nextLine();
			
			char arr[] = str.toCharArray();
			char revArr[] = new char[arr.length];
			
			int j = str.length()-1;
			for(int i = 0; i < arr.length; i++) {
				revArr[j] = arr[i];
				j--;
			}
			
			String revStr = new String(revArr);
			if(str.equals(revStr)) {
				System.out.println("Palindrome");
			} else {
				System.out.println("Not palindrome");
			}
			sc.close();
			
		}
	
	}
