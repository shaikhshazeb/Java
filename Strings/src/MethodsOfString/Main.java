package MethodsOfString;

public class Main {

	public static void main(String[] args) {
		
		String st = "KodNest Technologies";
		
		System.out.println("Original:  " + st);
		System.out.println("Lower: " +st.toLowerCase());
		System.out.println("Upper: " +st.toUpperCase());
		System.out.println("Ends with ies : " + st.endsWith("ies"));
		System.out.println("Starts With Kod: " + st.startsWith("Kod"));
		System.out.println("Index of N : " + st.indexOf('e'));
		System.out.println("Substring is: " + st.substring(5));
		System.out.println("Two Value Substring is: " + st.substring(5, 12));
		System.out.println("Char At: " + st.charAt(3));
		System.out.println("Rplace with: " + st.replace('o', 'p'));
		System.out.println("Empty: " + st.isEmpty());
		System.out.println("Blank: " + st.isBlank());
		System.out.println("lastIndexOf: " + st.lastIndexOf('e'));
		System.out.println("String length: " + st.length());
		System.out.println("Contains: " + st.contains("Kod"));
		
		String st2 = " World ";
		System.out.println("Trim: " + st2.trim());
		System.out.println("Concatination: " + st.concat(st2));

	}

}
