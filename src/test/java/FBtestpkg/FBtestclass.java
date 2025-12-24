package FBtestpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import FBbasepkg.FBbaseclass;
import FBdatapkg.FBdataclass;
import FBpagepkg.FBpageclass;

public class FBtestclass extends FBbaseclass {
	
	@Test
	public void loginverify()
	{
		FBpageclass fb1 = new FBpageclass(driver);
		
		String x1 = "D:\\new.xlsx";
		String sheet = "Sheet1";
		int rowcount = FBdataclass.rowcount(x1, sheet);
		for (int i=1; i<=rowcount;i++)
		{
			String username = FBdataclass.getcellvalue(x1, sheet, i, 0);
			String pwd = FBdataclass.getcellvalue(x1, sheet, i, 1);
			fb1.loginpage(username, pwd);
			fb1.loginclick();
			System.out.println("username= "+username);
			System.out.println("password= "+pwd);
			String actualTitle = driver.getTitle();
	        Assert.assertTrue(actualTitle.contains("Facebook"),
	                "Login failed for user: " + username);

		}
		
		
	}

}
