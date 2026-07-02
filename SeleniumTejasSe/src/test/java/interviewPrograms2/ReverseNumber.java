package interviewPrograms2;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num =12345;
	    int rev = 0;
	    
	    while(num>0) {
	    	
	    	int digit =num%10;
	    	System.out.println(digit);
	    	rev=rev*10+digit;
	    	System.out.println(rev);
	    	num=num/10;
	    }
	    System.out.println("Reverse Number >>>"+rev);
	    
	    
	    int num2 =987654;
	    int rev2 =0;
	    while(num2>0){
	    	
	    	int digit2 =num2%10;
	    	rev2=rev2*10+digit2;
	    	num2=num2/10;
	    	
	    }
	    System.out.println(rev2);
	}

}
