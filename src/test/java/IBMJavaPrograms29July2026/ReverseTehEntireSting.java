package IBMJavaPrograms29July2026;

public class ReverseTehEntireSting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String Str = "i am Learing java";
		String [] arr = Str.split(" ");
		StringBuilder rev = new StringBuilder(); 
		
		for(int i=arr.length-1;i>=0;i--) {
			
		rev=rev.append(arr[i]+" ");	
		}
		

		String newString = rev.toString().trim();
		System.out.println(newString);
		/*
		 * String s="tejasss karqle"; char[]a=s.toCharArray(); for(int i
		 * =0;i<a.length;i++);{ int count=0; for(int j=0;j<a.length;j++) {
		 * if(a[i]==a[j]) { count++; } } if(count==1) { System.err.println(a[i]); } }
		 * 
		 * 
		 */	
		for(int i=0;i<=newString.length()-1;i++) {
			
			
			char ch =newString.charAt(i);
			
			if(newString.indexOf(ch)==newString.lastIndexOf(ch)) {
		
				System.out.print(ch);
			}
		}
	}
	
	
	

}
