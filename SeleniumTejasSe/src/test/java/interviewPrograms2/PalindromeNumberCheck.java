package interviewPrograms2;

public class PalindromeNumberCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      int num = 121;
      int rev=0;
     int original=num;
      while(num>0) {
    	  
    	  int digit=num%10;
    	  rev=rev*10+digit;
    	  num=num/10;
    	  System.out.println(rev);
    	  
      }
      
      System.out.println(original+" "+rev);
      if(original==rev) {
    	  System.out.println("Palendrom");
      }else {
    	  System.out.println("not Palendrom");
      }
      
	}

}
