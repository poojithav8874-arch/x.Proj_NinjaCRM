package org.ninjacrm.Campagin.module;

import java.io.IOException;

import org.ninjacrm.genericutility.FileUtility;
import org.ninjacrm.genericutility.JavaUtility;
import org.ninjacrm.genericutility.WebDriverUtility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import objectrepository.CompaignsPage;
import objectrepository.CreateCampaignPage;
import objectrepository.DashBoardPage;

public class TC002_VerifyUserIsAbleToCreateCampaignWithAllFieldsImplementingConfigurationAnnotation2 {
	
	private static final WebDriver driver = null;

	@Test
	
	public void test() throws IOException, InterruptedException {
		
		//create a object for genericUtility classes
		JavaUtility jutil = new JavaUtility();
		
		WebDriverUtility wutil = new WebDriverUtility();
		
		FileUtility futil = new FileUtility();
		
		//read data from java utility file
		String RANDOMDATA = jutil.toGenerateRandomData();
		
		//entering data in campaign page content
		String CAMPAIGNNAME = futil.readDataFromExcelFile("Sheet1", 3, 0)+RANDOMDATA;
		String CAMPAIGNSTATUS = futil.readDataFromExcelFile("Sheet1", 3, 1);
		String TARGETSIZE = futil.readDataFromPropertiesFile("sheet1",5,2);
		String EXPECTEDCLOSEDATE = futil.readDataFromExcelFile("Sheet1", 5, 3);
		String DESCRIPTION = futil.readDataFromExcelFile("Sheet1", 5, 5);
		
		//VerifyUserIsAbleToCreateCampaignWithAllFields - Test Script
		DashBoardPage dashboard = new DashBoardPage(driver);
		dashboard.getCampaignsLink().click();
		
		//To clic campaign page
		CompaignsPage campaignpage = new CompaignsPage(driver);
		campaignpage.getCreateCampaigns().click(); 
		
		//To create campaignpage

		CreateCampaignPage createcampaignpage = new CreateCampaignPage(driver);
		createcampaignpage.withAllFields(CAMPAIGNNAME,CAMPAIGNSTATUS, TARGETSIZE, EXPECTEDCLOSEDATE, DESCRIPTION);
		
		createcampaignpage.getCampaignNameTextField().sendKeys(CAMPAIGNNAME);
		createcampaignpage.getTargetSizeTextField().sendKeys(TARGETSIZE);
		createcampaignpage.getcreatePageButton().click();
		
		String EXPECTEDRESULT = "Campaign"+CAMPAIGNNAME+"Successfully Added";
		
		Thread.sleep(2000);
		WebElement closeIcon = createcampaignpage.gettoMessageCloseIcon();
		wutil.toMoveToElement(driver, closeIcon);
		
		WebElement TOMESSAGE = createcampaignpage.gettoMessage();
		String ACTUALRESULT = TOMESSAGE.getText();
		
		System.out.println(ACTUALRESULT);
		
		
		Assert.assertEquals(ACTUALRESULT, EXPECTEDRESULT);		
	}

}

