package interviewPrograms2;

public class ReverseSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="Java Selenium Automation Testing";
		
		String[] rev=str.split(" ");
	System.out.println(rev.length);
	System.out.println(rev[0]);
			for(int i=rev.length-1;i>=0;i--) 
			{ System.out.print(rev[i]+" ");
			  
			  }
			 
		}
	}


