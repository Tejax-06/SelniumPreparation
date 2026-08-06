package interviewPrograms2;

public class palindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str ="madam";
		str =str.toLowerCase();
		 String rev ="";
		 for(int i=str.length()-1;i>=0;i--){
			 rev=rev+str.charAt(i);
				 
			 }
		       rev.toLowerCase();
				 System.out.println(rev);
				 
				 if(str.equals(rev)) {
					 System.out.println(str+" Is Palendrom");
			 }
				 else {
					 System.out.println("not Palendrom");
				 }
	
		
	}
		 
	}


