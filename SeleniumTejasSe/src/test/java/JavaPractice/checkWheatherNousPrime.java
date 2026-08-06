package JavaPractice;

public class checkWheatherNousPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int n= 18;
		boolean isprime = false ;
		for(int i=2;i<n;i++) {
			
			if(n%i==0) {
				 isprime=true;
				break;
			}
		}
	
	if(isprime==false) {
		System.out.println("prime");}
	else {
		System.out.println(" not Prime");
	}

}}
