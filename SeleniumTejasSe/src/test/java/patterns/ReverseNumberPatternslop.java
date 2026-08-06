package patterns;

public class ReverseNumberPatternslop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    
		int n=9;
		for(int i=1;i<=n;i++) {
			for(int j=i;j>=1;j--) {
				System.out.print(j+" ");
			}
			System.out.println(" ");
		}
		
		
		
		for(int i=n;i<=1;i--) {
			for(int j=n;j>=i;j--) {
				System.out.print(j+"  ");
			}
			System.out.println("  ");
		}
	}

}
