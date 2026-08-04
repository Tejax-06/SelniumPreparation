package IBMJavaPrograms;

public class removeString {

	
	
	public static String removeNumbers(String input) {
		
		
		String output="";
		for(int i =0;i<input.length();i++) {
			
			char ch =input.charAt(i);
			if(ch>='0' && ch<='9') {
				output+=ch;
			}
			
			
		
			
		}
		return output;
	}
	
	
	public static String removeCharacters(String input1) {
		//String input1="";
		return input1.replaceAll("[^0-9]","");
	}
	
	public static void main(String[] args) {
		String st ="12f8jh";
		System.out.println(removeCharacters(st));
	}
	
	
	
}
