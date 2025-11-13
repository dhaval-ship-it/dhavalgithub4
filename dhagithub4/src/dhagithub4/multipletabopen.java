package dhagithub4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class multipletabopen {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		  
			driver.get("https://www.google.com/");
			
			  String originalWindow = driver.getWindowHandle();
		  driver.switchTo().newWindow(WindowType.TAB);
		  
		  driver.get("https://www.facebook.com/");
		    // The driver is now focused on the newly opened blank tab
		  driver.switchTo().window(originalWindow);
		  
		  driver.findElement(By.id("APjFqb")).sendKeys("Art of Testing");
		  Thread.sleep(5000);
		  driver.findElement(By.xpath("//*[@id=\"jZ2SBf\"]/div[1]/span")).click();
		  
		  
		 
		   	
		        	
		        
		         
		            
		            
		        }
		        
		        
		        
		       
		    
		

	}


