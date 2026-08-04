package IBMJavaPrograms;

public class printOnlynumbersFromString {

	
	public static String printNumbersOnly(String input) {
		
		return input.replaceAll("[^0-9]","");
	}
	
	public static void main(String[] args) {
		
		String str ="123gjhgjhg6$";
		
		System.out.println(printNumbersOnly(str));
	}
}
