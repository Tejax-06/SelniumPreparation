package interviewPrograms2;

import java.util.Arrays;

public class RvereseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			
			int ary[]= {1,2,5,2,8,0,};
			
			int length =ary.length;
			Arrays.sort(ary);
			
			for(int i=length-1;i>=0;i--) {
				System.out.print(ary[i]+" ");
			}
			
			System.out.println();
			for(int i=0;i<=length-1;i++) {
				System.out.print(ary[i]+" ");
			}
			
		}
	}


