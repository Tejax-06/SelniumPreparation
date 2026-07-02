package JavaPractice;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoVeDuplicatesFromList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		ArrayList<String> list = new ArrayList<>();
		
		list.add("Tejas");
		list.add("Tejs");
		list.add("Tjas");
		list.add("Teja");
		list.add("Tejas");
		
		System.out.println(list.size());
		System.out.println(list);
		
		Set<String> set=new LinkedHashSet<>(list);
		System.out.println(set);

		
	}

}
