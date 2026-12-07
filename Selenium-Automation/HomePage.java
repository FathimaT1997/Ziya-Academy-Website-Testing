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

public class HomePage {

	public static void main(String[] args)  {

 WebDriver driver=new ChromeDriver();
           driver.get("https://www.ziyaacademy.co.in/");
           driver.manage().window().maximize();
           
                   
   // Test=1 Locate Explore Courses button and wait until clickable
           
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
           
                WebElement exploreButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Explore Courses']")));
                 
                exploreButton.click();  
                   
  //Test=2 Locate Browse Our Courses
                     
                JavascriptExecutor jsExecutor=(JavascriptExecutor)driver;
                jsExecutor.executeScript("window.scrollBy(0, 700);");
        		   
                WebElement BrowseOurCourses =driver.findElement(By.xpath("//button[normalize-space()='Browse Our Courses']"));
                BrowseOurCourses.click(); 
           
  // Test=3 Mouse hover to the designing,front end and testing image
           
               JavascriptExecutor jsExecutor2=(JavascriptExecutor)driver;
               jsExecutor2.executeScript("window.scrollBy(0, 700);");
                      
               WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(15));

               WebElement courseImage = wait3.until( ExpectedConditions.visibilityOfElementLocated(  By.xpath("//img[@alt='Course Offerings']")));
                 
               System.out.println("Image displayed: " + courseImage.isDisplayed()); 
               
  // Test =4 Click all four course sections
               
                WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(15));
                             
                  // Scroll to Our Courses section
                JavascriptExecutor jsExecutor3=(JavascriptExecutor)driver;
                jsExecutor3.executeScript("window.scrollBy(0, 1200);");
                             
                             
                 String[] courses = { "School Coaching", "NIOS/IGNOU", "IT Training","Skill Development"};
                             
                             
                             // Click all four course sections
                         
                for (String course : courses) {WebElement courseSection = wait4.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[normalize-space()='" + course + "']")));

                courseSection.click();
                                  
                System.out.println(  course + " clicked successfully" );
                                        
                driver.navigate().back();
                                  
                wait4.until(ExpectedConditions.urlToBe("https://www.ziyaacademy.co.in/" )); 
                                                   
               
   //Test=5 Click previous student review and next
                     
                 JavascriptExecutor jsExecutor4=(JavascriptExecutor)driver;
                 jsExecutor4.executeScript("window.scrollBy(0, 1350);");
                     

                  WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(15));
                     
                   WebElement Reviewprevious = wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Previous testimonial']")));
                   Reviewprevious.click();   
                                 
                   WebElement Reviewnext = wait5.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Next testimonial']")));
                   Reviewnext.click();       
               
 //Test=6 click Submit button of the Fill the Get Started Form with valid credentials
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
                               	
                 WebElement submit6=driver.findElement(By.xpath("//button[@type='submit']"));
                 submit6.click();
                                         
               WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(15));
                WebElement successMessage6 = wait6.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//*[contains(text(),'Thank you! Your enquiry has been sent successfully!')]")));
               System.out.println("Success message: " + successMessage6.getText()); 
                                
 //Test=7 click Submit button of the Fill the Get Started Form without valid credentials
                    JavascriptExecutor jsExecutor5=(JavascriptExecutor)driver;
                     jsExecutor5.executeScript("window.scrollBy(0,2590);");
                                
                                
                    WebElement submit=driver.findElement(By.xpath("//button[@type='submit']"));
                    submit.click();
                                
                   WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(15));
                   WebElement successMessage = wait7.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//*[contains(text(),'Please fill the form before submitting.')]")));
                   System.out.println("Success message: " + successMessage.getText());       
                        		           		       
                                //Click on Join Now

                    WebElement Joinnow=wait7.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Join Now']")));
                    Joinnow.click();
                                                            
  //Test=8 Social media and contact us validation in bottom page
                     JavascriptExecutor js7=(JavascriptExecutor)driver;
                     js7.executeScript("window.scrollTo(0, document.body.scrollHeight)");
                                
                                
                      WebElement instagram=driver.findElement(By.xpath("//img[@alt='Instagram']"));
                     instagram.click();
                                             
                                
                       WebElement linkedin=driver.findElement(By.xpath("//img[@alt='LinkedIn']")); 
                       linkedin.click();  
                                
                                
                       WebElement facebook=driver.findElement(By.xpath("//img[@alt='Facebook']")); 
                       facebook.click();   
                                
  //Test=9 contact us Location Open and cancel
                        JavascriptExecutor js=(JavascriptExecutor)driver;
                      js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
                                
                       WebElement location=driver.findElement(By.xpath("//img[@alt='Map']"));
                        location.click();
                                           
                      WebDriverWait wait9 = new WebDriverWait(driver, Duration.ofSeconds(15));
                                      
                      WebElement cancelButton = wait9.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Cancel']")));
                      cancelButton.click();
                                           
                        WebElement openButton = wait9.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Open']")));
                        openButton.click();   
                                  
                                  
  //Test=10 Check when click on telephone icon it will copy the phone number
                                  
                           JavascriptExecutor js1=(JavascriptExecutor)driver;
                         js1.executeScript("window.scrollTo(0, document.body.scrollHeight)");
                                  
                          WebElement telephone=driver.findElement(By.xpath("//img[@alt='Phone']"));
                           telephone.click();
                                             
                          WebElement Message = driver.findElement(By.xpath("//*[contains(text(),'Phone number copied')]"));
                         System.out.println(" message: " + Message.getText());     
                                       
 //Test=11 when click on mail icon it will redirect to mail page
                                       
                         JavascriptExecutor js2=(JavascriptExecutor)driver;
                         js2.executeScript("window.scrollTo(0, document.body.scrollHeight)");
                                       
                        driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(10));
                         WebElement mail=driver.findElement(By.xpath("//img[@alt='Mail']"));
                         mail.click();
                                       
                                                                                                         
                                
	}
	}                      

	
}