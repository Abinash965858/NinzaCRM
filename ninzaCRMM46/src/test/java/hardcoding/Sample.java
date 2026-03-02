package hardcoding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Sample {

	public static void main(String[] args) {
		Date d=new Date();
		System.out.println(d);//fri jan 30 10:26:02 IST 2026
		SimpleDateFormat simple=new SimpleDateFormat("dd-MM-yyyy");
		String currentdate=simple.format(d);
		System.out.println(currentdate);//after 45 days //30-01-2026
		Calendar cal=simple.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 45);
		String expectedCloseDate =simple.format(cal.getTime());
		System.out.println(expectedCloseDate);//16-03-2026
		
	}
}
