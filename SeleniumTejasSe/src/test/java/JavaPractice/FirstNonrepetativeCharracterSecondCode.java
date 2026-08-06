package JavaPractice;

public class FirstNonrepetativeCharracterSecondCode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str= "madam";
		
		for(int i=0;i<str.length();i++) {
			
			char ch =str.charAt(i);
			
			if(str.indexOf(ch)==str.lastIndexOf(ch)) {
				
				System.out.println("Fisrt Non repetatuve Character"+" -->>"+ch);
				break;
			}
		}
		
	}

}
