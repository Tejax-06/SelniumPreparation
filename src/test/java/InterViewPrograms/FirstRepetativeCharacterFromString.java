package InterViewPrograms;

public class FirstRepetativeCharacterFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="autiomation";
		
		for(int i=0;i<str.length();i++) {
			
			char ch=str.charAt(i);
			
			if(str.indexOf(ch)!=str.lastIndexOf(ch)) {
				
				System.out.println(ch);
				break;
			}
		}
	}

}
