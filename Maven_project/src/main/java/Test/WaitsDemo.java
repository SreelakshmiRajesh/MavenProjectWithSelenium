package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver d=new ChromeDriver();
		d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		d.manage().timeouts().implicitlyWait(Duration.ofMinutes(1));
		
		WebDriverWait w=new WebDriverWait(d, Duration.ofMinutes(1));
		
		//WEB
		//WAITS ARE OF THREE TYPES
		//1.IMPLICIT WAIT
		//EXPLICIT WAIT-THREAD.SLEEP(200)
		//FLUENT WAIT
		
		WebElement username=w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
		username.sendKeys("Admin");
		//Expectedcondition is predefine class from org.openqa.selenium package
		//it will until the webelement get displayed 
		
		WebElement password =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));
		password.sendKeys("admin123");
		
		WebElement loginbtn = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Login')]")));
		loginbtn.click();
		
		WebElement pim = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(.,'PIM')]")));
		pim.click();
		
		
		WebElement add = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Add')]")));
		add.click();
		
		WebElement firstname = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstName']")));
		firstname.sendKeys("sreelakshmi");
		
		WebElement middlename = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@placeholder,'Middle Name')]")));
		middlename.sendKeys("rajesh");
		
		WebElement lastname = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@placeholder,'Last Name')]")));
		lastname.sendKeys("babu");
		
		WebElement save = w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(.,'Save')]")));
		save.click();
		
		
		
		
		
		
		

	}

}