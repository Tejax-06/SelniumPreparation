package IBMJavaPrograms;

public class printonlyAlphabets {

	
	public static String printOnlyAl(String input) {
		
		return input.replaceAll("[^A-Za-z]","");
	}
	
	public static void main(String [] args) { 
		
		String str = "vghgj6784tt689$#";
		System.out.println(printOnlyAl(str));
	}
}
