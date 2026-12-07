package ZiyaTestcases;



import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AboutPage {

	  public static void main(String[] args) throws InterruptedException {
		 WebDriver driver=new ChromeDriver();
         driver.get("https://www.ziyaacademy.co.in/");
         driver.manage().window().maximize();
         
//Navigate to About Page
         
      Thread.sleep(1000);
      WebElement aboutpage=driver.findElement(By.xpath("//*[text()='About']"));
                 aboutpage.click();
                 
                                
 //Test=1 Mouse hover the Innovation
                 
                JavascriptExecutor jsExecutor=(JavascriptExecutor)driver;
                          jsExecutor.executeScript("window.scrollBy(0,1600);");
                          
                          
                  WebElement innovation=driver.findElement(By.xpath("//*[text()='Innovation']"));
                  Actions actions=new Actions(driver); 
                  actions.moveToElement(innovation).perform();
                  
                  WebElement innovationnote=driver.findElement(By.xpath("//*[text()='Encouraging students to experiment, create, and think beyond boundaries.']"));  
                 String note=innovationnote.getText();
                  System.out.println("Note displayed under Innovation: "+note); 
                 
 //Test=2 Click on Whatsapp icon it should navigate to whatsapp page
                 
                 WebElement whatsapp=driver.findElement(By.xpath("//a[@title='Chat on WhatsApp']"));            
                		              whatsapp.click();
                		              
                		              
                //if click cancel it should stay on the same page without navigating to whatsapp		              
                 WebElement cancelButton = driver.findElement(By.xpath("//button[normalize-space()='Cancel']"));
                                cancelButton.click();	         
                      
  //Test 3    When click on Back to Top icon it should moves to top of the page          
                                
                JavascriptExecutor jsExecutor3=(JavascriptExecutor)driver;
                         jsExecutor3.executeScript("window.scrollTo(0, document.body.scrollHeight);");
                            
                       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                             
                    WebElement Backtotop=driver.findElement(By.xpath("//button[@title='Back to Top']"));
                    Backtotop.click();              
 
	}

}
