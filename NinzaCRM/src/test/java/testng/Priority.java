package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
	@Test(priority=1)
	public void createCampaign()
	{
	Reporter.log("Campaign created",true);
	}
@Test(priority=2)
public void upadteCampaign()
{
Reporter.log("Campaign updated",true);
}
@Test(priority=3)
public void deleteCampaign()
{
Reporter.log("Campaign deleted",true);
}

}
