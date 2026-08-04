package IBMJavaPrograms;

public class replaceallNumbers {

	public static String pringtAl(String input) {
		return input.replaceAll("[^A-Za-z]","");
		
	}
	public static void main(String[] args) {
		String str ="ab1987h";
		System.out.println( pringtAl(str));
	}
}
