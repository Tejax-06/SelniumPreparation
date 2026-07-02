package patterns;

public class DecrementRowPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int n=9;
		for(int i=n;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println(" ");
		}
	}

}
