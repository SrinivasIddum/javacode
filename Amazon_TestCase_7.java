package amazonTestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Amazon_TestCase_7 
{
	@Test
	public void productDetarisPage() throws InterruptedException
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
		WebElement e2= driver.findElement(By.id("twotabsearchtextbox"));
		e2.sendKeys("Shoe for men casual");
		e2.sendKeys(Keys.ENTER);
		// Selecting the 1st iteam
		driver.findElement(By.xpath("(//img[@class='_c2Itd_image_pQREQ'])[1]")).click();
		// 7. that the product detail page displays all necessary information (price, reviews, description)
		// Able to see the Price of the item
		/*WebElement actual = driver.findElement(By.xpath("(//span[@class='a-price-whole'])[1]"));
		s1.assertEquals(actual.isDisplayed(), true);
		
		// Able to see the Reviews
		WebElement actual1 = driver.findElement(By.id("averageCustomerReviewsAnchor"));
		s1.assertEquals(actual1.isDisplayed(), true);*/
		
		//  Able to see the Discription
		WebElement actual2 = driver.findElement(By.xpath("//div[@id='productDescription_feature_div']/h2"));
		s1.assertEquals(actual2.isDisplayed(), true);
		
		s1.assertAll();
		
	}

}
