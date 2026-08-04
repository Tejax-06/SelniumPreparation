package interviewPrograms2;

public class reveserTheWordsonString2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str = "Java Selenium Automation Testing";
		
		String[] ary = str.split(" ");
		int number =ary.length;
		System.out.println(number);
		
		for(int i=number-1;i>=0;i--) {
			System.out.print(ary[i]+" ");
		}
		
	}

}
