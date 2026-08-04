package IBMJavaPrograms29July2026;

public class reverseWordsInstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "I Love Java";
		String [] words = str.split(" ");
		String rev ="";
		for(int i=words.length-1;i>=0;i--) {
			
			rev =rev+words[i]+" ";
			
			
		}
		System.out.println(rev.trim());
	}

}
