package interviewPrograms2;

import java.util.Scanner;

public class PrimeNumber2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter Number");
		int number =sc.nextInt();
		
		boolean isprime = true;
		
		if(number<=1) {
			 isprime = false;
			
		}
		else {
			for(int i=2;i<number;i++) {
				if(number%i==0) {
					
					isprime=false;
					break;
				}
			}
			
		}
		if(isprime) {
			System.out.println("its an prime number");
		}
		else {
			System.out.println("its an not prime number");
		}
	}

}
