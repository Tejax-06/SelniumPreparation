package IBMJavaPrograms;

public class PrimeNumberf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int num = 17;
		boolean isPrime = true;
		
		if (num==1) {
			System.out.println(+num+" its An prime Number");
		}
		else {
			
		
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				
	         isPrime=false;
			
			
		}
		}
		if(isPrime==true) {
			System.out.println(+num+" its an Prime number");
		}
		else {
		    System.out.println(+num+"not an prime number");
		}
		}
	}

}
