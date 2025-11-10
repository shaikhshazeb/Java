package Level_4_Logic_and_Application;

import java.util.Scanner;

public class Smallest_Word {

	public static void main(String[] args) {
		    Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String st = sc.nextLine();
	        
	        String arr[] = st.split(" ");
	        String smallWord = "";
	        int minLength = 9;
	        for(String wd: arr) {
	        	if(wd.length() < minLength) {
	        		minLength = wd.length();
	                smallWord = wd;
	        	}
	        }
	        
	        System.out.println("Small word: " + smallWord);
	        sc.close();

	}

}
