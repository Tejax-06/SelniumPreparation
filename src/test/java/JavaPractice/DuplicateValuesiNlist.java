package JavaPractice;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateValuesiNlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> list=new ArrayList<>();
		

             list.add("Java");
             list.add("Selenium");
             list.add("Java");
             list.add("API");
             list.add("Selenium");
             
             Set<String> unique = new LinkedHashSet<>();
             Set<String> duplicate = new LinkedHashSet<>();
             for(String value:list) {
            	 
            	 if(!unique.add(value)) {
            		 duplicate.add(value);
            		 
            	 }
            	             }
             System.out.println(unique);
        	 System.out.println(duplicate);

	}
	
	

}
