
public class replaceNumbers {

	
	public static String replaceAl(String input) {
		
		return input.replaceAll("[^A-Za-z]", "");
	}
	
	public static void main(String[] args) {
		String str ="12wujyfg6";
		System.out.println(replaceAl(str));
	}
}
