package amazonTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Amazon_TestCase_1 extends BaseClass
{
	@Test
	public void userRegisteration() throws InterruptedException
	{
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
		String actual = driver.getCurrentUrl();
		String expected = "https://www.amazon.in/?ref_=nav_ya_signin";
		SoftAssert s1 = new SoftAssert();
		s1.assertEquals(actual, expected);
		s1.assertAll();
		
	}

}
