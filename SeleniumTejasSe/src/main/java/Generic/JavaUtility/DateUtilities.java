package Generic.JavaUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateUtilities {
	
	public String GetCurrentSystemDateORTime(String Formate) {
		
		Date date = new Date();
		SimpleDateFormat sdf= new SimpleDateFormat(Formate);
		String currentSystemDateorTime = sdf.format(date);
		return currentSystemDateorTime;
	}
	
	public String GetOffsiteDate (String Fomrate,int value) {
		
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat(Fomrate);
		sdf.format(date);
		Calendar cal = sdf.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,value);
		String requiredDate  = sdf.format(cal.getTime());
		return requiredDate ; 
	}

}
