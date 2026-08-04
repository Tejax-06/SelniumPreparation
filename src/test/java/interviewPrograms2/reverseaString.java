package interviewPrograms2;

public class reverseaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str ="Selenium i ma";
		String rev ="";
		
		for(int i =str.length()-1;i>=0;i--) 
		{ 
			rev =rev+str.charAt(i);
			
		}
		
		System.out.println(rev);
		
		StringBuilder reverse = new StringBuilder(rev).reverse();
		System.out.println(reverse.toString());
		
	
		
		String str2 ="i Am Tejas";
		
		String rev2 ="";
		
		for(int i=str2.length()-1;i>=0;i--) {
			rev2=rev2+str2.charAt(i);
			
		}
		System.out.println(rev2);
		
		String str3 ="java";
		StringBuilder sb = new StringBuilder(str3);
		//sb.reverse();
		System.out.println(sb.reverse());
          System.out.println(sb.append("class"));
          str3.toLowerCase();
}
	
	
	
}

