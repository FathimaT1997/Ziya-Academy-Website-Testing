package ZiyaTestcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EnquiryPage {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
	        driver.get("https://www.ziyaacademy.co.in/");
	        driver.manage().window().maximize();
	        
	        Thread.sleep(1000);
	         WebElement Enquiry=driver.findElement(By.xpath("//*[text()='Enquiry']")) ;   
	         Enquiry.click();
	         
	         
	         JavascriptExecutor jsExecutor1=(JavascriptExecutor) driver;
	         Thread.sleep(1000);
		       jsExecutor1.executeScript("window.scrollBy(0, 1600);");  

	         
	         //Test=1 click Submit button of the Fill the Get Started Form with valid credentials
             WebElement Fullname=driver.findElement(By.xpath("//input[@type='text']"));
             Fullname.sendKeys("Fathima");
             
             WebElement emailfield=driver.findElement(By.xpath("//input[@type='email']"));
             emailfield.sendKeys("abc@gmail.com");
             
             WebElement phonefield=driver.findElement(By.xpath("//input[@type='tel']"));
             phonefield.sendKeys("9994500000");
             
             WebElement areaofinterest=driver.findElement(By.xpath("//select[contains(@class,'rounded-lg')]"));
           		   areaofinterest.click();
           	Select select=new Select(areaofinterest);
           	select.selectByVisibleText("Internships");
           	
            WebElement selectinterest=driver.findElement(By.xpath("//select[option[normalize-space()='Choose your internships']]"));
           		selectinterest.click();
           	Select select1=new Select(selectinterest)	;
           	select1.selectByVisibleText("React JS");
           	
           WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
                     submit.click();
                     
             WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement successMessage6 = wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//*[contains(text(),'Thank you! Your enquiry has been sent successfully!')]")));
            System.out.println("Success message: " + successMessage6.getText());  
            
            //Test=2 click Submit button of the Fill the Get Started Form without valid credentials
            JavascriptExecutor jsExecutor2=(JavascriptExecutor)driver;
            jsExecutor2.executeScript("window.scrollBy(0,2590);");
            
            
            WebElement submit1=driver.findElement(By.xpath("//button[@type='submit']"));
            submit1.click();
            
             WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(15));
            WebElement successMessage = wait2.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//*[contains(text(),'Please fill the form before submitting.')]")));
             System.out.println("Success message: " + successMessage.getText());       
    		           		       
            // Test=3 Click on Join Now

             WebElement Joinnow=wait2.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Join Now']")));
            Joinnow.click();
            

	}

}
