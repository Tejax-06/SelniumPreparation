package interviewPrograms2;


public class LargestElementinanArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {12, 45, 7, 89, 34};
		
		int size = arr.length;
		
		int max =arr[0];
		
		for(int i=0;i<size;i++) {
			
			if(arr[i]>max) {
				
				max=arr[i];
				
			}
		
		}
		System.out.println(max);

	}

}
