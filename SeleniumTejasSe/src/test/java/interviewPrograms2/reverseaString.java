package interviewPrograms2;

public class reverseaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str ="Selenium";
		String rev ="";
		
		for(int i =str.length()-1;i>=0;i--) 
		{ 
			rev =rev+str.charAt(i);
			
		}
		
		System.out.println(rev);
		
		StringBuilder reverse = new StringBuilder(rev).reverse();
		System.out.println(reverse.toString());
		
	}

}
