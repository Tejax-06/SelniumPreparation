package IBMJavaPrograms29July2026;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Printtheduplicatecharactersinastring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "automation";
		//char [] ch=str.toCharArray();
		HashSet<Character> unique = new HashSet<>();
		HashSet<Character> duplicate = new HashSet<>();
		
		for(int i =0;i<str.length();i++) {
			
			char ch =str.charAt(i);
			
			if(!unique.add(ch)) {
				
				duplicate.add(ch);
			}
		}
		
		int size = duplicate.size();
		System.out.println(duplicate.size());
		System.out.println(duplicate);
		
		
		List<Character> list = new ArrayList<>(duplicate);
		
		for(int i=0;i<size;i++) {
			System.out.println(list.get(i));
		}
		
				
	}

}
