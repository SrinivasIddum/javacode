package amazonTestNG;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Amazon_TestCase_11 
{
	@Test
	public void ableToCheckAddress() throws InterruptedException
	{
		SoftAssert s1 = new SoftAssert();
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement e1= driver.findElement(By.xpath("//span[@class='nav-line-2 ']"));
		e1.click();
		driver.findElement(By.id("ap_email_login")).sendKeys("vasu9238@gmail.com");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		driver.navigate().refresh();
		driver.findElement(By.xpath("//input[@maxlength='1024']")).sendKeys("Vasu@222");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		// 11. Validate the entire checkout process, including address selection, payment method selection, and order review.
		WebElement e2= driver.findElement(By.xpath("//select[@name='url']"));
		e2.click();
		Select s2 = new Select(e2);
		s2.selectByValue("search-alias=electronics");
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.xpath("(//span[@dir='auto'])[31]")).click();
		
		// Product added to cart
		driver.findElement(By.id("a-autoid-3-announce")).click();
		// Goto cart
		driver.findElement(By.xpath("(//span[@class='a-button a-button-span11 a-button-base a-button-small'])[1]")).click();
		
		// Checking is the item is added and proceed to checkout
		//WebElement e3=driver.findElement(By.xpath("//input[@name='proceedToRetailCheckout']"));
		driver.findElement(By.xpath("(//img[@class='sc-product-image'])[1]")).click();
		//Parent window
		String parentwindow = driver.getWindowHandle();
		
		// get the parent and child window ids
		Set <String> allwindows = driver.getWindowHandles();
		for (String window : allwindows)
		{
			if(!window.equals(parentwindow))
			{
				driver.switchTo().window(window);
			}
		}
        Thread.sleep(2000);
        driver.findElement(By.id("buy-now-button")).click();
        // Checking the title of the page
        /*String actual= driver.getTitle();
        s1.assertEquals(actual, "Place Your Order - Amazon Checkout");*/
        
        //including address selection
        WebElement e4=driver.findElement(By.id("deliver-to-address-text"));
        s1.assertEquals(e4.isDisplayed(), true);
        
		s1.assertAll();
		
	}

}