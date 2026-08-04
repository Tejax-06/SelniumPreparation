package IBMJavaPrograms29July2026;

public class PrintOvelsFromTheString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "automation";
		
		for(int i = 0;i<str.length();i++) {

			char ch = str.charAt(i);
			
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				System.out.println(ch);
			}
	}

	}
	}
