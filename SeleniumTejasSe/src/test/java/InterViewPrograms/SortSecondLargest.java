package InterViewPrograms;

import java.util.Arrays;

import org.apache.poi.hpsf.Array;

public class SortSecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {10, 20, 5,60, 40, 30};
		
	   Arrays.sort(arr);
	   int size =arr.length;
	   System.out.println(size);
	   System.out.println(arr[2]);
	 String ary = Arrays.toString(arr);
	 System.out.println(ary);
	 
	int max=arr[0];
	for(int i=0;i<arr.length;i++) {
		
		if(arr[i]>max) {
			max=arr[i];
		}
		
		
	}
	System.out.println("Maximum Value+++=="+max);

	
	int min =arr[0];
	
	for(int i=0;i<arr.length;i++) {
		
		if(arr[i]<min) {
			arr[i]=min;
		}
	}
	System.out.println("Min Va,ue Inatty ++>>> "+min);
	}
	
	
	

}
