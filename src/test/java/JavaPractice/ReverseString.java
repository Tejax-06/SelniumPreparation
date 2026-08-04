package JavaPractice;

public class ReverseString {

	public static void main(String[] args) {

		String str = "tejas";
		String rev ="";
		int length = str.length()-1;
		for(int i=length;i>=0;i--) {
			
			rev =rev+str.charAt(i);
		}
		System.out.println(rev);
		
		String str1 ="My NAme tejas";
		String rev1 = "";
		for(int i=str1.length()-1;i>=0;i--) {
			
			rev1 =rev1 + str1.charAt(i);
	}
         System.out.println(rev1);
	
	}
}
