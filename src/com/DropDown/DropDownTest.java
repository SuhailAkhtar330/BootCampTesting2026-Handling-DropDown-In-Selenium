package com.DropDown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;


import org.openqa.selenium.support.ui.Select ;

import java.util.List;

import utility.Helper;

// write a selenium program using webdriver count number of items in list box and print in console

public class DropDownTest {

	public WebDriver driver;
	
	@Test
	public void launch() throws Exception {
		
		driver = Helper.startBrowser("GC");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		WebElement country_Dropdown = driver.findElement(By.id("country"));
		Select countrylist = new Select(country_Dropdown);
		countrylist.selectByIndex(9); // India
		Thread.sleep(5000);
		
		WebElement option = countrylist.getFirstSelectedOption();
		String countryindex = option.getText();
		System.out.println(countryindex);
		
		List<WebElement> country_list = countrylist.getOptions();
		int total_country = country_list.size();
		
		System.out.println("Total Country's in DropDownlist: "+ total_country );
		
		for(WebElement ele : country_list) {
			System.out.println("COuntry Names are : "+ ele.getText());
		}
		
		driver.quit();
		
	}
}
