package amazonTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Amazon_TestCase_8 
{
	@Test
	public void searchingProductWithPrice() throws InterruptedException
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
		
		// 8. Check if products can be sorted by relevance, price, rating, etc.
		WebElement e2= driver.findElement(By.xpath("//select[@name='url']"));
		e2.click();
		Select s2 = new Select(e2);
		s2.selectByValue("search-alias=electronics");
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.xpath("(//span[@dir='auto'])[31]")).click();
		
		// Selecting item prices between 5000-10000
		WebElement e3=driver.findElement(By.xpath("(//span[@class='a-price-whole'])[1]"));
		s1.assertEquals(e3.isDisplayed(), true);
		
		s1.assertAll();
		
	}

}