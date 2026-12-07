package ZiyaTestcases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContactusPage {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
	        driver.get("https://www.ziyaacademy.co.in/");
	        driver.manage().window().maximize();
	        
	        Thread.sleep(1000);
	         WebElement Career=driver.findElement(By.xpath("//*[text()='Contact Us']")) ;   
	         Career.click();
	         
	         JavascriptExecutor jsExecutor1=(JavascriptExecutor) driver;
	         Thread.sleep(1000);
		       jsExecutor1.executeScript("window.scrollBy(0, 600);");  

	         WebElement NameField=driver.findElement(By.xpath("//input[@name='name']"));  
	            NameField.sendKeys("abcd");   
	            
	            
	            WebElement mailField=driver.findElement(By.xpath("//input[@name='email']"));  
	            mailField.sendKeys("abc@gmail.com");   
	                    
	            WebElement phoneField=driver.findElement(By.xpath("//input[@name='phone']"));  
	            phoneField.sendKeys("9876541230"); 
	            
	            WebElement subject=driver.findElement(By.xpath("//input[@name='subject']"));  
	            subject.sendKeys("Game Developer Tutor"); 
	            
	            WebElement message=driver.findElement(By.xpath("//textarea[@name='message']"));  
	            message.sendKeys("validating career page"); 
	            
	            
	          WebElement sendmessage = driver.findElement(By.xpath("//button[@type='submit']"));  
	            sendmessage.click();	
	         
	}

}
