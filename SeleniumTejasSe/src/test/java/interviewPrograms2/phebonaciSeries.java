package interviewPrograms2;

public class phebonaciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a=0;
		int b=1;
		for(int i=0;i<=10;i++) {
			
	      System.out.print(a+" ,");		
	      
	      int c=a+b;
	       a=b;
	       b=c;
	      
	     // System.out.println("next a value"+a);
	      // System.out.print(a+",");
		}
		
	}

}
