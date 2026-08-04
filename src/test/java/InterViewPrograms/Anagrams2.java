package InterViewPrograms;

import java.util.Arrays;

public class Anagrams2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1="Army";
		String str2="Mary";
		
		str1=str2.toLowerCase();
		str2=str1.toLowerCase();
		
		char[] array1=str2.toCharArray();
		char[] array2=str1.toCharArray();
		
		Arrays.sort(array1);
		Arrays.sort(array2);
		
		if(Arrays.equals(array1, array2)) {
			
			System.out.println("Anagrams");
		}
		else {
			System.out.println("Not Anagrams");
		}
	}

}
