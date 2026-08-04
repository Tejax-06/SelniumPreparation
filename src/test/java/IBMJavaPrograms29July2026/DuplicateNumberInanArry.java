package IBMJavaPrograms29July2026;

public class DuplicateNumberInanArry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     //int [] arr = {10,20};
     int[] arr = {10, 20, 30, 20, 40, 10, 50};
     
    int length = arr.length;
    
    for(int i=0;i<length;i++) {
    	
    	for(int j=i+1;j<length;j++) {
    		if(arr[i]==arr[j]) {
    			System.out.println(arr[i]);
    			break;
    		}
    	}
    	
    	
    }
    
    
    
	}

}
