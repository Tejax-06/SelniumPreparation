package interviewPrograms2;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import java.util.Set;

public class CountFrequencyofEachCharacterMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="Count Frequency of Each Character";
		String[] aray= str.split(" ");
		String repllace = str.replaceAll(" ", "");
		System.out.println(repllace);
		String newString =Arrays.toString(aray);
		System.out.println(newString);
		
		String str1="programming";
		
		HashMap<Character,Integer> map= new HashMap<>();
		map.put('p', 6);
		map.put('q', 3);
		map.remove('q');
		map.put('z', 3);
		System.out.println(map);
		System.out.println(map.get('p'));
		boolean contains= map.containsKey('p');
		System.out.println("Key..>>"+contains);
		 contains= map.containsValue(4);
		 System.out.println("value ...>>"+contains);
		 System.out.println(map.keySet());
		System.out.println(map.values());
		System.out.println(map.entrySet());
		System.out.println(map.size());
		map.get('p');
		
		Random random = new Random();
		int number =random.nextInt(2)+28;
		System.out.println(number);
		
		HashMap<Character,Integer> map1=new HashMap<>();
		
		for(int i=0;i<str1.length();i++) {
			
			char char1 = str1.charAt(i);
			if(map1.containsKey(char1)) {
				
				map1.put(char1, map1.get(char1)+1);
				
			}
			else {
				map1.put(char1, 1);
			}
		}
		
		for(Map.Entry<Character, Integer> entry:map1.entrySet()) {
			 System.out.println(entry.getKey() + " = " + entry.getValue());
		}
		
		System.out.println(map1.get('p'));
		System.out.println(map1.keySet());
		Set<Entry<Character, Integer>> set = map.entrySet();
		
		System.out.println(map1.entrySet());
	}

}
