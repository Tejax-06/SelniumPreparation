package dataDrivenTesting;

import java.text.SimpleDateFormat;
import java.util.Date;

public class getCurrentDateAndOffsiteDate {
	public static void main(String[] args) {
		
		Date dt = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("EEEE, dd MMMM yyyy");
		String CurrentDate = sdf.format(dt);
		System.out.println(CurrentDate);
		
	}

}
