package JavaPractice;

public class FindLargesNumberinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arry[]= {10,30,40,10,40,60,10};
		
		//System.out.println(arry[6]);
		
		int max=arry[0];
		
		for(int i=0;i<arry.length;i++) {
			
			if(max<arry[i]) {
				max=arry[i];
			}
		}
		System.out.println(max);
	}

}
