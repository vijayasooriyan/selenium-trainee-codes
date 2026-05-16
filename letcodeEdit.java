package letcode;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;

public class letcodeEdit {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//launch browser
		
		ChromeDriver driver = new ChromeDriver();
		//Open url
		
		driver.get("https://letcode.in/edit");
		//fill form
		driver.findElement(By.id("fullName")).sendKeys("Surya");
		Thread.sleep(3000);
		
		driver.findElement(By.id("join")).sendKeys(" boy",Keys.TAB);
		String myValue = driver.findElement(By.id("getMe")).getAttribute("value");
		System.out.println("myValue is  "+ myValue);
		driver.findElement(By.id("clearMe")).clear();
		
		Thread.sleep(2000);  
		
		boolean confirm = driver.findElement(By.id("noEdit")).isEnabled();
		System.out.println(confirm);
		
		driver.navigate().back();
		String url = driver.getCurrentUrl();
		System.out.println("url");
		
		driver.navigate().refresh();
		
		driver.navigate().to("https://google.com");
		
		//driver.quit();
	}

}
