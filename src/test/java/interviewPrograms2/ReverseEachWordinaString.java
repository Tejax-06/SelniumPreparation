package interviewPrograms2;

public class ReverseEachWordinaString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str="Reverse Each Word in a String";
		//String rev = "";
		String array[]=str.split(" ");
		System.out.println(array.toString());
		int lenghth =array.length;
		System.out.println(lenghth);
		
		for(String words:array) {
			
			String rev ="";
			for(int i=words.length()-1;i>=0;i--) {
				rev=rev+words.charAt(i);
			}
			System.out.print(rev+" ");
		
		}
		System.out.println();
		
		
		String str2 ="Lead rat The Lead Mangement Crm";
		String [] aray2 =str2.split(" ");
		
		for(String words2:aray2) {
			
			
			String rev2="";
			for(int i=words2.length()-1;i>=0;i--) {
				
				rev2=rev2+words2.charAt(i);
				
			}
			System.out.print(rev2+" ");
		}
		
	}

}
