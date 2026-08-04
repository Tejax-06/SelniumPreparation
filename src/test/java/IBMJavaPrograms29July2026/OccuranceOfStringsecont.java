package IBMJavaPrograms29July2026;

import java.util.LinkedHashMap;

public class OccuranceOfStringsecont {

	public static void main(String[] args) {
		String str ="Automation";
		str =str.toLowerCase();
		LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
		
		for(int i=0;i<str.length();i++) {
		
			char ch =str.charAt(i);
			
			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}
			else {
				map.put(ch, 1);
			}
		}
		System.out.println(map);
		for(Character key:map.keySet()) {
	
			System.out.println(key+" == "+map.get(key));
		}
	}
	
	

}
