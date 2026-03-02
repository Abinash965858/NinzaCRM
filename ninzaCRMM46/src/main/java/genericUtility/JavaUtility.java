package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public String randomAlphabet() {
		Random rand=new Random();
		char Upper=(char)('A'+rand.nextInt(26));
		String RandomAlphabet=""+ Upper;
		return RandomAlphabet;
	}
	public int randomNumber() {
		Random rand=new Random();
		int RandomNumber=rand.nextInt(100);
		return RandomNumber;
	}
	public void currentDate() {
		Date d= new Date();
		SimpleDateFormat simple= new SimpleDateFormat("dd-MM-yyyy");
		simple.format(d);
	}
	public String expectedDate() {
		Date d= new Date();
		SimpleDateFormat simple= new SimpleDateFormat("dd-MM-yyyy");
		simple.format(d);
		Calendar cal=simple.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 45);
		String expectedCloseDate = simple.format(cal.getTime());
		return expectedCloseDate;
	}
}