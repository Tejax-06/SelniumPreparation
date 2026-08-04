package IBMJavaPrograms29July2026;

public class PrituniquenumberFromArry {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 20, 40, 10, 50};
		
		for(int i =0;i<arr.length;i++) {
			boolean isUnique = true;
			for(int j =0;j<arr.length;j++) {
				
				if(i!=j && arr[i]==arr[j]) {
					isUnique=false;
					break;
				}
				
			}
			if(isUnique) {
				System.out.println(arr[i]);
				
		}
		
		}
	}
}
