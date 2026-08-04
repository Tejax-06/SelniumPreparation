package InterViewPrograms;

import java.util.Arrays;

public class AnagramString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1 ="silent";
		String str2="listuen";
		
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		
		char[] aray1=str1.toCharArray();
		char[] aray2=str2.toCharArray();
		
		Arrays.sort(aray1);
		Arrays.sort(aray2);
		
		if(Arrays.equals(aray1, aray2)) {
			System.out.println("is Andrams");
		}
		else
		{
			System.out.println("Not Adrams");
		}
	}

}
