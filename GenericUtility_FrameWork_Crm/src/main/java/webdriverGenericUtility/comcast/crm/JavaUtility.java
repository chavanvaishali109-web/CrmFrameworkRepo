package webdriverGenericUtility.comcast.crm;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility
{
	public int getRandomNumber()
	{
		Random rdnm= new Random();
		int rndmno=rdnm.nextInt(5000);
		return rndmno;	
	}	
	public String getSysytemDateYDM()
	{
		Date dateObj = new Date();
		SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
		String date=sdf.format(dateObj);
		return date;
	}
	
	public String getRequiredDateYYDDMM(int days)
	{
		SimpleDateFormat sim= new SimpleDateFormat("yy-MM-dd");
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate=sim.format(cal.getTime());
		return reqDate;
		
	}
}
