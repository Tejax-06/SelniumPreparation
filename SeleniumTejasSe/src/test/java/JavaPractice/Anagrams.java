package JavaPractice;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

public class Anagrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str1 ="silent";
		String str2 = "listen";
		
		char arr1[]=str1.toCharArray();
		char arr2[]=str2.toCharArray();
		
		 Arrays.sort(arr1);
		 Arrays.sort(arr2);
		 
		 System.out.println(arr1);
		 System.out.println(arr2);
		 
		boolean equals= Arrays.equals(arr1, arr2);
		
		System.out.println(equals);
		
		Random random = new Random();
		int number1 = random.nextInt(1000);
		System.out.println(number1);
		
        StringBuilder number = new StringBuilder();
        System.out.println(number);

	}

	
	    

	        
	    }

