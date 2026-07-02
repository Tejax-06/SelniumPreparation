package JavaPractice;

public class CountOccurrenceofCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str ="Automation";
		
		for(int i=0;i<str.length();i++) {
			
			int count =1;
			
			for(int j=i+1;j<str.length();j++) {
				
				if(str.charAt(i)==str.charAt(j)) {
					count++;
				}
				
			}
			
			System.out.println(str.charAt(i)+"=="+count);
		}
	

}}
