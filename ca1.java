
package letcode;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import java.time.Duration;

public class ca1 {
    
    public static void main(String[] args) throws InterruptedException {
        
        System.setProperty("webdriver.chrome.driver", 
            "C:\\Users\\Student\\Downloads\\chromedriver-win64\\chromedriver.exe");
        
        WebDriver driver = new ChromeDriver();
        
        try {
            System.out.println("========== TEST EXECUTION STARTED ==========\n");
            
            // a. Open HTML file
            driver.get("file:///C:/Users/Student/Desktop/assessment.html");
            System.out.println("✓ a. HTML file opened");
            
            // b. Maximize browser
            driver.manage().window().maximize();
            System.out.println("✓ b. Browser maximized");
            
            // c. Full Name
            driver.findElement(By.id("name")).sendKeys("Test User");
            System.out.println("✓ c. Full Name: Test User");
            
            // d. Email
            driver.findElement(By.id("email")).sendKeys("test@gmail.com");
            System.out.println("✓ d. Email: test@gmail.com");
            
            // e. Password
            driver.findElement(By.id("password")).sendKeys("Test@123");
            System.out.println("✓ e. Password: Test@123");
            
            // f. Mobile Number
            driver.findElement(By.id("mobile")).sendKeys("0765643212");
            System.out.println("✓ f. Mobile: 0765643212");
            
            // g. Gender - Female
            driver.findElement(By.xpath("//input[@value='female']")).click();
            System.out.println("✓ g. Gender: Female");
            
            // h. Hobbies - Reading & Music
            driver.findElement(By.id("reading")).click();
            driver.findElement(By.id("music")).click();
            System.out.println("✓ h. Hobbies: Reading, Music");
            
            // i. Country - Sri Lanka (FIXED selector)
            driver.findElement(By.id("country")).sendKeys("Sri Lanka");
            System.out.println("✓ i. Country: Sri Lanka");
            
            // j. Experience Slider - Value 8
            WebElement slider = driver.findElement(By.id("experience"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].value = 8;", slider);
            System.out.println("✓ j. Experience: 8");
            
            // k. Date of Birth
            driver.findElement(By.id("dob")).sendKeys("2000-01-01");
            System.out.println("✓ k. Date of Birth: 2000-01-01");
            
            // l. Submit button (First submission)
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            System.out.println("✓ l. Form submitted successfully");
            
            Thread.sleep(2000);
            
            // m. Clear name and submit to get validation message
            driver.findElement(By.id("name")).clear();
            System.out.println("\n--- VALIDATION TEST ---");
            System.out.println("✓ Name field cleared");
            
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            System.out.println("✓ Submit clicked with empty name");
            
            Thread.sleep(1000);
            
            // n. Capture and print validation message
            WebElement nameField = driver.findElement(By.id("name"));
            String validationMsg = nameField.getAttribute("validationMessage");
            
            System.out.println("\n=========================================");
            System.out.println("VALIDATION MESSAGE:");
            System.out.println(validationMsg);
            System.out.println("=========================================");
            
            // Verify test passed
            if (validationMsg != null && !validationMsg.isEmpty()) {
                System.out.println("\n✅ TEST PASSED! Validation message captured successfully.");
            } else {
                System.out.println("\n❌ TEST FAILED! No validation message found.");
            }
            
        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            Thread.sleep(3000);
            driver.quit();
            System.out.println("\n========== TEST EXECUTION COMPLETED ==========");
        }
    }
}