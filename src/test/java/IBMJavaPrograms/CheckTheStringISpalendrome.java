package IBMJavaPrograms;

public class CheckTheStringISpalendrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		String str ="Madam";
		str =str.toLowerCase();
		char[] str2 = str.toCharArray();
		
		int length =str2.length;
		System.out.println(length);
		for(int i=length-1;i<=0;i--) {
			char c = str2[i];
			System.out.println(c);
		}
		
	
		
		
	}
	

}
