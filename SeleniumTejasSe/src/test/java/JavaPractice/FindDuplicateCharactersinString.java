package JavaPractice;

public class FindDuplicateCharactersinString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   
		String str="selesniumm";
		
		for(int i=0;i<str.length();i++) {
			for(int j=i +1 ;j<str.length();j++) {
				
				if(str.charAt(i)==str.charAt(j)) {
					System.out.print(str.charAt(i)+"  ");	
				}
				
			}
					}
		System.out.println(str.length());
		System.out.println(str.charAt(0));

	}

}
