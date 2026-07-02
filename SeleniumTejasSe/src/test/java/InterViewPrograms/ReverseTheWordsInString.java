package InterViewPrograms;

public class ReverseTheWordsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	String str=	"Tejas Mohan Karale";
	
	String[] stri=str.split(" ");
	
	
	for(String stri1:stri) {
		
		//System.out.println(stri1);
		
		String rev=" ";
		
		for(int i=stri1.length()-1;i>=0;i--) {
			rev=rev+stri1.charAt(i);
		}
		
		System.out.print(rev);
	}
	}

}
