package JavaPractice;

public class FirstNonReoeatedcharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "automation";
		
		for(int i =0;i<str.length();i++) {
			
			char ch =str.charAt(i);
			if(str.indexOf(ch)==str.lastIndexOf(ch)) {
				
				System.out.println("First non Rpetative character"+" "+ch);
				break;
			}
		}
	}

}
