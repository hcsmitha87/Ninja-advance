package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOn {
	@Test
	public void createCampaign()
	{
	Reporter.log("Campaign created",true);
	}
@Test(dependsOnMethods="createCampaign")
public void upadteCampaign()
{
Reporter.log("Campaign updated",true);
}
@Test(dependsOnMethods={"createCampaign","upadteCampaign"})
public void deleteCampaign()
{
Reporter.log("Campaign deleted",true);
}


}
