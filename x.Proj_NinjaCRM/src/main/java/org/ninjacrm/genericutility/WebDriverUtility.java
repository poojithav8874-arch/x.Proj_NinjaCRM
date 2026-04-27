package org.ninjacrm.genericutility;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
	
	/**
	 * This is the method to maximize the browser
	 * @param driver
	 */
	
	public void toMaximize(WebDriver driver) {
		
		// maximize the browser
		
		driver.manage().window().maximize();
	}
	
	
	
	
	/**
	 * This is the method to minimize the browser
	 * @param driver
	 */
	public void toMinimize(WebDriver driver) {
		
		// minimize the browse
		driver.manage().window().maximize();
		
	}
	
	
	/**
	 * This method is used to full screen the browser
	 * @param driver
	 */
	public void toFullscreen(WebDriver driver) {
		
		driver.manage().window().fullscreen();
	}
	
	
	/**
	 * This method is used to the browser width and height
	 * @param driver
	 * @param width
	 * @param height
	 */
	
	public void ToSetsize(WebDriver driver,int width,int height) {
		
		Dimension di = new Dimension(width, height);
		driver.manage().window().setSize(di);
		
	}
	
	
	/**
	 * This is method to capture the height and width of the browser
	 * @param driver
	 * @return
	 */
	public Dimension ToGetSize(WebDriver driver) {
		Dimension result = driver.manage().window().getSize();
		return result;
	}
	
	
	/**
	 * This method is used for select option from drop down based on index
	 * @param element
	 * @param index
	 */
	
	public void toSelectByIndex(WebElement element,int index) {
		
		//create object for select class and pass webElement reference
		Select sc = new Select(element); 
		sc.selectByIndex(index);
	}
	
	/**
	 * 
	 * @param driver
	 * @param source
	 * @param xOffset
	 * @param yOffset
	 */
	
	public void toDragAndDrop(WebDriver driver, WebElement source, int xOffset, int yOffset) {
		
		Actions act = new Actions(driver);
		act.dragAndDropBy(source, xOffset, yOffset).perform();
		
		
	}
	
	/**
	 * This is the method is used for select option from drop and down on value
	 * @param element
	 * @param index
	 */
	public void toSelectByValue(WebElement element,String value) {
		
		Select sc = new Select(null);
		sc.selectByValue(value);
	}
	
	/**
	 * This is the method is used for select option from drop and down on Text
	 * @param element
	 * @param text
	 */
	public void toSelectByVisibleText(WebElement element, String text) {
		
		Select sc = new Select(element);
		sc.selectByVisibleText(text);
		
	}
	
	/**
	 * This method is used to scroll amount
	 * @param driver
	 * @param x
	 * @param y
	 */
	public void toScrollByAmount(WebDriver driver, int x, int y) {
		
		Actions a = new Actions(driver);
		a.scrollByAmount(0, 700);
		
		
	}
	
	/**
	 * This method is used to scroll element
	 * @param element
	 * @param x
	 * @param y
	 */
	public void toScrollByElement(WebDriver driver, WebElement element) {
		
		Actions act = new Actions(driver);
		act.scrollToElement(element);
		
		
	}




	public void toMoveToElement(WebDriver driver, WebElement closeIcon) {
		// TODO Auto-generated method stub
		
	}




	public void toImplicitlyWait(WebDriver driver, int i) {
		// TODO Auto-generated method stub
		
	}
		
}