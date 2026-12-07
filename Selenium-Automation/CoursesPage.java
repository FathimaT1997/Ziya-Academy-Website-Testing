package ZiyaTestcases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CoursesPage {

	public static void main(String[] args) throws InterruptedException {
		 
			 WebDriver driver=new ChromeDriver();
	         driver.get("https://www.ziyaacademy.co.in/");
	         driver.manage().window().maximize();
	         
	         Thread.sleep(1000);
	          WebElement courses=driver.findElement(By.xpath("//*[text()='Courses']")) ;   
	          courses.click();
	          
	       WebElement allCourses = driver.findElement(By.xpath("//*[contains(normalize-space(.),'All Courses')]"));
	  		  allCourses.click();
	         
	  		   WebElement SkillDevelopment=driver.findElement(By.xpath("//*[text()='Skill Development']")) ;   
	             SkillDevelopment.click(); 
	    
	            WebElement academic=driver.findElement(By.xpath("//*[text()='Academic']")) ;   
	            academic.click();  
    

	            
		         //search a course and click view details 
		       JavascriptExecutor jsExecutor=(JavascriptExecutor) driver;
		       Thread.sleep(1000);
		       jsExecutor.executeScript("window.scrollBy(0, 600);");
		    
		       WebElement Search=driver.findElement(By.xpath("//input[@type='text']")) ; 
		                  Search.sendKeys("MA SOCIOLOGY");
            
		                  
		         WebElement  viewdetails=driver.findElement(By.xpath("//*[text()='View Details']")) ;     
		                    viewdetails.click();     
		                    
		                    
		                    JavascriptExecutor jsExecutor1=(JavascriptExecutor) driver;
		                    Thread.sleep(1000);
		     		       jsExecutor1.executeScript("window.scrollBy(0, 1800);");   
		     		       
		     	//	    Enquiry form   
		     		       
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
		             
		                                
              
}
	
	
	}