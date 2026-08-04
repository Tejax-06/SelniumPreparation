package interviewPrograms2;

import java.util.Arrays;

public class Anagrams2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str1="listen";
		String str2 ="silent";
		
		char[] ary1 = str1.toCharArray();
		char[] ary2 = str2.toCharArray();

        Arrays.sort(ary1);
       Arrays.sort(ary2);
       
       System.out.println(Arrays.toString(ary1));
       System.out.println(Arrays.toString(ary2));
     boolean status =Arrays.equals(ary1, ary2);
     
     if(status==true) {
    	 System.out.println("Anagram");
     }
     else {
    	 System.out.println("Not Anagram");
     }}}
     
  


