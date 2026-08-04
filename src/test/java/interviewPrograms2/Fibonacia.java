package interviewPrograms2;

public class Fibonacia {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		   int a=0;
		     int b=1;
		    
		     for(int i=0;i<=10;i++) {
		    	 
		    	 System.out.println(a);
		    	 
		    	 int c=a+b;
			     a=b;
			     b=c;
		     }
		     
		     int ar[]= {0,20,30};
		     
		     int sum =0;
		     for(int num:ar) {
		    	 sum =sum+num;
		     }
		     System.out.println(sum);
			}
	}


