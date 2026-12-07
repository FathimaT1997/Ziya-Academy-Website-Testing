package ZiyaTestcases;

import java.time.Duration;
import java.util.PrimitiveIterator.OfDouble;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CareerPage {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
	        driver.get("https://www.ziyaacademy.co.in/");
	        driver.manage().window().maximize();
	        
	        Thread.sleep(1000);
	         WebElement Career=driver.findElement(By.xpath("//*[text()='Career']")) ;   
	         Career.click();
	         JavascriptExecutor jsExecutor=(JavascriptExecutor) driver;
	         Thread.sleep(1000);
		       jsExecutor.executeScript("window.scrollBy(0, 600);");

//Click on View more
		       
		       WebElement viewMore = driver.findElement( By.xpath("//button[contains(normalize-space(),'View More')]"));
			  	    	viewMore.click();
			  	    	
			  	    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
			  	    		   
			  	  WebElement backToCareer = wait.until( ExpectedConditions.visibilityOfElementLocated(
			  		        By.xpath("//h2[contains(normalize-space(.),'Back to Career')]") ));	   

			  		backToCareer.click();     	
				  	    	
			  	  JavascriptExecutor jsExecutor1=(JavascriptExecutor) driver;
			         Thread.sleep(1000);
				       jsExecutor1.executeScript("window.scrollBy(0, 600);");   

				       WebElement apply = driver.findElement( By.xpath("//button[contains(normalize-space(),'Apply')]"));
			  	    	apply.click();
			  	    	
//			  		    Enquiry form   
		     		       
				          WebElement NameField=driver.findElement(By.xpath("//input[@name='name']"));  
				            NameField.sendKeys("abcd");   
				            
				            WebElement mailField=driver.findElement(By.xpath("//input[@name='email']"));  
				            mailField.sendKeys("abc@gmail.com");   
				                    
				            WebElement phoneField=driver.findElement(By.xpath("//input[@name='phone']"));  
				            phoneField.sendKeys("9876541230");   
				            	            
				            
				            WebElement message=driver.findElement(By.xpath("//textarea[@name='message']"));  
				            message.sendKeys("validation field"); 
				            
				            WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));  
				            checkbox.click();
				            
				            
				            WebElement submit = driver.findElement(By.xpath("//button[@type='submit']"));  
				            submit.click();	
		       
				          
				            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(15));
                            WebElement successMessage = wait2.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//*[contains(text(),' Thank you! Your enquiry has been sent successfully!')]")));
                            System.out.println("Success message: " + successMessage.getText()); 
                             
				            
	}

}
