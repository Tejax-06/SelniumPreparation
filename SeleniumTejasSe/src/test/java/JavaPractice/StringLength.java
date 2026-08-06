package JavaPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.List;

public class StringLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String Str ="My Name is Badhs";
		int count =0;
		for(int i=0;i<Str.length();i++) {
			char chra = Str.charAt(i);
		
			if(chra==' ') {
				count++;
				
			}
			
			
			
		}
		System.out.println(Str.length());
		System.out.println(Str.length()-count);
		
		
		int n=10;
		int sum = n+'A';
		System.out.println(sum);
		
		
		//Reverse The syring 
		String Str2= "Selenium";
		String rev="";
		for(int i=Str2.length()-1;i>=0;i--) {
			Str.charAt(i);
			rev=Str2.charAt(i)+rev;
		}
		System.out.println(rev);
		System.out.println(rev.length());
		
		
		
		String Sentance ="My Name Is Tejas";
		
		String Words[]= Sentance.split(" ");

		System.out.println(Arrays.toString(Words));
		
		String reverse="";
		
		for(int i =Words.length-1;i>=0;i--) {
			
			reverse=reverse +Words[i]+" ";
		}
		System.out.println(reverse);
		
		
		//Remove Duplicate Chaeracter
		String str="programming";
		String str2="";
		for(int i=0;i<str.length()-1;i++) {
			for(int j=1;j<str.length()-1;j++) {
				
				if(str.charAt(i)==str.charAt(j)) {
					
					str2=str2+str.charAt(i);
				}
			}
		}
		System.out.println(str2);
		
		//Remove duplicate character from string
		
		String str1="Programming";
		
		Set<Character> set=new LinkedHashSet<>();
		
		for(int i=0;i<str1.length();i++) 
		{
			set.add(str1.charAt(i));
			
		}
		
		String result ="";
		
		for(Character ch:set) {
			result=result+ch;
		}
		
		System.out.println(result);
		
	
		// Second remove Character From String
		
		String str3 = "leadrat";
		String result1="";
        Set<Character> set2= new LinkedHashSet<>(); 		
        
        for(int i =0;i<str3.length()-1;i++) {
        	
        	set2.add(str3.charAt(i));
        	
        }
        for(Character ch1:set2) {
        	
        	result1=result1+ch1;
        	
        }
		List<Character> list1=new ArrayList<>(set2);
		list1.get(2);
		System.out.println(list1);
        System.out.println(result1);
        
        System.out.println(list1.get(2)+" <<---atr Indec 2   ==list1 Size==>  "+
        list1.size());
        
        
       //phibonaci series
        
        int a=0 ,b=1;
        
        for(int i=0;i<=10;i++) {
        	
        	System.out.print(a+" ");
        
        int c;
        c=a+b;
        a=b;
        b=c;
        }
        
        //prime number
        
        int prime=17;
       boolean isPrime=true;
       
       for(int i=2;i<prime;i++) {
    	   
    	   if(prime%i==0) {
    		   
    		   isPrime=false;
    	   }
    	   
    	 
       }
       System.out.println();
       if(isPrime==true) {
    	   System.out.println(prime+"  is prime Number");
       }
       else {
    	   System.out.println(prime+"  Not An prime Number");
       }
	}
}
	
		



