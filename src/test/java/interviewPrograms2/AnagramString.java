package interviewPrograms2;

import java.util.Arrays;

public class AnagramString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		String str1="listen";
	    String str2="silent";
	    
	   char[] array1 = str1.toCharArray();
	   char[] array2 =str2.toCharArray();
	   
	 Arrays.sort(array1);
	   Arrays.sort(array2);
	   System.out.println(Arrays.toString(array1));
	   System.out.println(Arrays.toString(array2));
	   System.out.println(array1);	   
	   if(Arrays.equals(array1, array2)) 
	   {System.out.println("are nagream Same");
	   }else {
		   System.out.println("not Same");
	   }

	}

}
