package IBMJavaPrograms29July2026;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class RemoveDuplicatesfromArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(10);
		list.add(40);
		list.add(20);
		System.out.println(list);
		System.out.println(list.size());
		LinkedHashSet <Integer> set = new LinkedHashSet<>(list);
		System.out.println(set);
		System.out.println(set.size());
	}

}
