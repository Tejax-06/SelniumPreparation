package IBMJavaPrograms29July2026;

import java.util.Random;

public class Generaterandomnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Random number = new Random();
		int number2 = 100 +number.nextInt(120);
		System.out.println(number2);
	}

}
