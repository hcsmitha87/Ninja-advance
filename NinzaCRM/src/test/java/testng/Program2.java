package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Program2 {
	@Test
	public void createCampaign()
	{
	Reporter.log("Campaign created",true);
	}
@Test
public void upadteCampaign()
{
Reporter.log("Campaign updated",true);
}
@Test
public void deleteCampaign()
{
Reporter.log("Campaign deleted",true);
}

}
