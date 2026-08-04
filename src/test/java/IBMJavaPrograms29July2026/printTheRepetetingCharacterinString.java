package IBMJavaPrograms29July2026;

import java.util.HashSet;

public class printTheRepetetingCharacterinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "Automation";
		str = str.toLowerCase();
		
		HashSet<Character> unique = new HashSet<>();
		HashSet<Character> duplicate = new HashSet<>();
		
		for(int i=0;i<str.length();i++) {
			
			char ch = str.charAt(i);
			
			if(!unique.add(ch)) {
				duplicate.add(ch);
			}
		}
		
		for(char ch1:duplicate) {
		
			System.out.println(ch1);
		}
	}

}
