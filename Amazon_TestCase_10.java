package amazonTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Amazon_TestCase_10 
{
	@Test
	public void addProductToCart() throws InterruptedException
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
		
		// 10. Test updating item quantities and removing items from the cart.
		WebElement e2= driver.findElement(By.xpath("//select[@name='url']"));
		e2.click();
		Select s2 = new Select(e2);
		s2.selectByValue("search-alias=electronics");
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.xpath("//span[text()='₹5,000 - ₹10,000']")).click();
		
		// Product added to cart
		driver.findElement(By.id("a-autoid-3-announce")).click();
		// Goto cart
		driver.findElement(By.xpath("(//span[@class='a-button a-button-span11 a-button-base a-button-small'])[1]")).click();
		// Increase the item
		driver.findElement(By.xpath("((//button[@class='a-declarative'])[2])")).click();
		Thread.sleep(3000);
		
		// Updating item quantities
		WebElement e3=driver.findElement(By.xpath("//span[text()='2']"));
		e3.click();
		Thread.sleep(3000);
		// Delete the iteam
		driver.findElement(By.xpath("(//span[@data-feature-id='delete-active'])[1]")).click();
		
		//driver.findElement(By.xpath("(//button[@class='a-declarative'])[1]")).click();
		//Thread.sleep(3000);
		/*s1.assertEquals(e3.isDisplayed(), true);
		
		s1.assertAll();*/
		
	}

}
