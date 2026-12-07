package ZiyaTestcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ServicePage {

	public static void main(String[] args) {

		 WebDriver driver=new ChromeDriver();
        driver.get("https://www.ziyaacademy.co.in/");
        driver.manage().window().maximize();
        
       
         WebElement service=driver.findElement(By.xpath("//*[text()='Service']")) ;   
         service.click();

	}

}
