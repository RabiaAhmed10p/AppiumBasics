package MobileAutomation.AndroidAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class eCommerce_tc_2_AddToCart extends BaseTest {
	
	@Test
	
	public void FillForm() {
		driver.findElement(By.id("android:id/text1")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Aruba\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text= 'Aruba']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Rabia Ahmed");
		driver.hideKeyboard();
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		//String toastMessage = driver.findElement(By.xpath("(//android.widget.Toast)[1]")).getDomAttribute("name");
		//Assert.assertEquals(toastMessage, "Please enter your name");
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Air Jordan 9 Retro\"));"));
		int productCount= driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
		for(int i=0; i<productCount; i++) {
			
			String productName= driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
			if(productName.equals("Air Jordan 9 Retro")){
				 driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart"))
	              .get(i).click();  
	        break;                
			}
		}
			driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			wait.until(ExpectedConditions.attributeContains(
				    By.id("com.androidsample.generalstore:id/toolbar_title"),
				    "text", "Cart"));
			String cartProduct= driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
			Assert.assertEquals(cartProduct, "Air Jordan 9 Retro");
			
		}
		
	}
	


