package Advance;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


public class ExpectedDate {

	public static void main(String[] args) {
		Date date = new Date();
		System.out.println(date);
		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
		String current = sim.format(date);
		System.out.println(current);
		Calendar cal= sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH, 30);
		String Reqdate = sim.format(cal.getTime());
		System.out.println(Reqdate);

	}

}
