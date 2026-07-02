package interviewPrograms2;

public class factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int num=4;
		int fact =1;
		
		for(int i=num;i>0;i--) {
			System.out.println(fact+"*"+i);
			fact=fact*i;
			
			
		}
		System.out.println(fact);
	}

}
