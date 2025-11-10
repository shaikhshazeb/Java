package OOPS;

public class Shazeb {
	String name;
	int rollNo;

	public static void main(String[] args) {
		Shazeb  sh = new Shazeb();
		sh.name = "shazeb";
		sh.rollNo = 12;
		sh.sleep();
		sh.reading();
		System.out.println(sh.name);
		System.out.println(sh.rollNo);
		
	}
	
	public void sleep() {
		System.out.println("sleeping...");
	}
	public void reading() {
		System.out.println("readinig...");
	}

}
