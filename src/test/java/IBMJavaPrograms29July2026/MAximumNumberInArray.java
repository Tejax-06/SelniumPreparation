package IBMJavaPrograms29July2026;

import java.util.Arrays;

public class MAximumNumberInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {10, 45, 78, 23, 89, 12};

		int length =arr.length;
		
		int max =arr[0];
		for(int i=1;i<length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			
		}
		System.out.println(max);
		System.out.println(length);
		Arrays.sort(arr);
		System.out.println(arr[1]);
	}

}
