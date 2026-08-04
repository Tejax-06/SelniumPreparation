package IBMJavaPrograms29July2026;

import java.util.LinkedHashSet;

public class RemoveDuplicateCharactersFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str = "automation";
		LinkedHashSet<Character> set = new LinkedHashSet<>();
		
		for(int i =0;i<str.length();i++) {
		
		char ch =str.charAt(i);
		
		set.add(ch);
	}
		
		for(Character ch1 :set) {
			
			System.out.print(ch1+" ");
		}
		System.out.println();
		System.out.println(set);
	}
}
