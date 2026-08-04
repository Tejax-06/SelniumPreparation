package IBMJavaPrograms29July2026;

import java.util.Random;

public class GenaretRandomNumbersWithintheRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Random random = new Random();
		int number = 10+random.nextInt(200);
		System.out.println(number);
	}

}
