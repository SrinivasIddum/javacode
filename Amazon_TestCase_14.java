package amazonTestNG;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Amazon_TestCase_14 
{
	@Test
	public void give5StarRate() throws InterruptedException
	{
		SoftAssert s1 = new SoftAssert();
		ChromeDriver driver = new ChromeDriver();
		//EdgeDriver driver = new EdgeDriver();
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
		
		// 14. Go to orders page and click on your last ordered product and give 5 star ratings
		// selecting Ordes box
		driver.findElement(By.xpath("//span[text()='& Orders']")).click();
		
		// clicking on drop-down
		WebElement e2= driver.findElement(By.xpath("(//span[@class='a-button-inner'])[2]"));
		e2.click();
		
		Select s2 = new Select(e2);
		s2.selectByIndex(4);
		driver.findElement(By.xpath("(//li[@role='presentation'])[4]")).click();
        
        
        /*//able to apply Coupon
        driver.findElement(By.xpath("//input[@name='ppw-claimCode']")).sendKeys("vasu9238@gmail.com");
        WebElement e4= driver.findElement(By.xpath("(//input[@type='submit'])[2]"));
        e4.click();

        s1.assertEquals(e4.isDisplayed(), true);
        
		s1.assertAll();*/
		
	}

}
