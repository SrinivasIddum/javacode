package amazonTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Amazon_TestCase_6 
{
	@Test
	public void searchingWithFilters() throws InterruptedException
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
		
		// 6. Verify that searching with filters (e.g., category, price range) fields accurate results.
		WebElement e2= driver.findElement(By.xpath("//select[@name='url']"));
		e2.click();
		Select s2 = new Select(e2);
		s2.selectByValue("search-alias=electronics");
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		driver.findElement(By.xpath("//img[@class='nav-categ-image']"));
		String actualtext1= driver.getTitle();
		s1.assertEquals(actualtext1, "Buy Electronic Products Online with Up to 60% OFF at Amazon.in");
		
		s1.assertAll();
		
	}

}
