package org.ninjacrm.Campagin.module;


import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import businessclassutility.BaseClass;
import objectrepository.CompaignsPage;
import objectrepository.CreateCampaignPage;
import objectrepository.DashBoardPage;


@Listeners(org.ninjacrm.genericutility.ListenerUtility.class)

public class TC001_VerifyUserAbleToCreateCompaignWithMandatoryFieldsImplementingConfigureAnnotation extends BaseClass {
	
	@Test(retryAnalyzer = org.ninjacrm.genericutility.RetryAnalyzerUtility.class)
	public void test() throws InterruptedException{
		
		Reporter.log("@test-  Testcase and validation",true);
		
		//RandomData
		String RANDOMDATA = jutil.toGenerateRandomData();
		
		//read the data from external resource file
		String CAMPAIGNNAME1 = futil.readDataFromExcelFile("Sheet1", 4,  0)+RANDOMDATA;
		String TargetSize = futil.readDataFromExcelFile("sheet1", 4, 1);
		
		//VerifyUserAbleToCreateCampaignWithMandatoryFieldsImplementatingConfigurationAnnotatio 
		DashBoardPage dashboardpage = new DashBoardPage(driver);
		dashboardpage.getCampaignsLink().click();
		 
		//hard wait
		Thread.sleep(1000);
		
		CompaignsPage campaignpage = new CompaignsPage(driver);
		campaignpage.getCreateCompaignsButton().click();
		  
		//hard wait
		Thread.sleep(1000);
		CreateCampaignPage createcampaignpage = new CreateCampaignPage(driver);
		campaignpage.getCampaignsId().sendKeys(CAMPAIGNNAME1);
		campaignpage.getTargetSizeTextField().sendKeys(TargetSize);
		campaignpage.getCreateCompaignsButton().submit();
		
		//hard wait
		Thread.sleep(1000);
		
 		String EXPECTEDRESULT = "Campaign " + CAMPAIGNNAME1 + " Successfully Added";
		//hard wait
		Thread.sleep(1000);
		
		WebElement closeIcon = dashboardpage.gettoMessageCloseIcon();
		wutil.toMoveToElement(driver, closeIcon);
		
		WebElement TOMESSAGE = dashboardpage.gettoMessage();
		String ACTUALRESULT = TOMESSAGE.getText();
		
		//hard wait
		Thread.sleep(1000);
		
		Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);
		
	}
}

