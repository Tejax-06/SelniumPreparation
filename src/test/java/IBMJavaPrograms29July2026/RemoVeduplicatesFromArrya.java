package IBMJavaPrograms29July2026;

import java.util.LinkedHashSet;

public class RemoVeduplicatesFromArrya {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {10, 20, 30, 20, 40, 10, 50};
		LinkedHashSet<Integer> set = new LinkedHashSet<>();
		for(int num :arr) {
			set.add(num);
		}
		System.out.println(set);
		
		for(int num1:set) {
			System.out.println(num1);
		}
	}

}
