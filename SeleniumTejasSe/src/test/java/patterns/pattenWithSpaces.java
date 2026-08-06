package patterns;

public class pattenWithSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n =7;
for(int i=1;i<=n;i++) {
	
	for(int j=2*n-i;j>i;j--) {
		System.out.print(" ");
	}
	
	for(int j=1;j<=i;j++) {
		System.out.print(j+" ");
	}
	
	System.out.println(" ");
}
	
		
		
	}

}
