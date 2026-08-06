package InterViewPrograms;

public class occuranceOfCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str="Automattion";
		
		for(int i=0;i<str.length();i++) {
			
			char ch =str.charAt(i);
			int count=0;
			for(int j=0;j<str.length();j++) {
				
				if(ch==str.charAt(j)) {
					count++;
				}
			}
			
			System.out.println(ch+" == "+count);
		}
	}

}
