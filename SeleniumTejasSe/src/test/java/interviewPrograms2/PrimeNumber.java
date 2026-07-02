package interviewPrograms2;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int number =19;
		boolean check=false;
		if (number <= 1) {
		    System.out.println("Not a Prime");
		    return;
		}
		for(int i=2;i<number;i++) {
			if(number%i==0) {
				check=true;
			
				break;
				
			}
			
			}
			if(check==true) {
				System.out.println("not prime");
			}
			else {System.out.println("prime");}
		}
	}


