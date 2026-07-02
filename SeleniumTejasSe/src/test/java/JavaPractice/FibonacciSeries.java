package JavaPractice;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=0;
		int b=1;
		
		for(int i =0;i<=10;i++) {
			System.out.print(a+" ");
			
			int c;
			c=a +b;//c=0+1;c==1//c=1+1=2//
			a=b;//a=1;//A=2//
			b=c;//b=1//b=2//
		}
		}
		
		
		

}
