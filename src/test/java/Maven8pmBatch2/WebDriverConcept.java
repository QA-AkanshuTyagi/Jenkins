package Maven8pmBatch2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WebDriverConcept {
 WebDriver driver;
	@Test
public void productSearch() throws InterruptedException {
		
		driver= new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
		
		WebElement searchBar=driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		
		searchBar.sendKeys("shoes");
		int count =4;
		for(int i=1;i<=count;i++) {
		searchBar.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		}
		
		searchBar.sendKeys(Keys.ENTER);
		
		Thread.sleep(5000);
driver.close();
	}
	@Test
public void loginUsingCorrectCreds() throws InterruptedException {
		
		driver= new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
		
		WebElement searchBar=driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		
		searchBar.sendKeys("shoes");
		int count =4;
		for(int i=1;i<=count;i++) {
		searchBar.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		}
		
		searchBar.sendKeys(Keys.ENTER);
		
		Thread.sleep(5000);
		driver.close();
	}
	
}
