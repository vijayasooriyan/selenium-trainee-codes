package letcode;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class LaunchChromeBrowser {

	    public static void main(String[] args) {
	    	//launch browser
	    	//System.setProperty("webdriver.chrome.driver","C://Users//VIJAYASOORIYAN.K//Downloads//chromedriver-win32//chromedriver.exe");
	    	
        ChromeDriver driver = new ChromeDriver();
        
      //load url
        driver.get("https://lms.fas.tc.esn.ac.lk/");
        
    	//click login btn
        driver.findElement(By.linkText("Log in")).click();
    	//enter email id
        driver.findElement(By.name("username")).sendKeys("2021com32");
    	//enter password 
        driver.findElement(By.name("password")).sendKeys("soorya234,");
    	//click login btn
        driver.findElement(By.id("loginbtn")).click();

    }
}