package MobileAutomation.AndroidAutomation;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class eCommerce_tc_2_SumInCart extends BaseTest {
	
	@Test
	
	public void SumOfCartProduct() throws InterruptedException {
		driver.findElement(By.id("android:id/text1")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Aruba\"));"));
		driver.findElement(By.xpath("//android.widget.TextView[@text= 'Aruba']")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Rabia Ahmed");
		driver.hideKeyboard();
		driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
		driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
	    driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();
	    driver.findElements(By.xpath("//android.widget.TextView[@text='ADD TO CART']")).get(0).click();

	    driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    wait.until(ExpectedConditions.attributeContains(
	        driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")),
	        "text", "Cart"));
	    
	    // Wait for the price elements to actually be on screen before reading
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.id("com.androidsample.generalstore:id/productPrice")));
	    
	    // Re-fetch each iteration to avoid stale references
	    int count = driver.findElements(By.id("com.androidsample.generalstore:id/productPrice")).size();
	    double totalSum = 0;
	    
	    for (int i = 0; i < count; i++) {
	        String amountString = driver.findElements(
	            By.id("com.androidsample.generalstore:id/productPrice")).get(i).getText();
	        Double price = getFormattedAmount(amountString);
	        totalSum = totalSum + price;
	    }

	    String displaySum = driver.findElement(By.id("com.androidsample.generalstore:id/totalAmountLbl")).getText();
	    Double displayFormattedSum = getFormattedAmount(displaySum);
	    Assert.assertEquals(totalSum, displayFormattedSum, 0.01);

	    WebElement ele = driver.findElement(By.id("com.androidsample.generalstore:id/termsButton"));
	    longPressGesture(ele);   // match your BaseTest method name

	    driver.findElement(By.id("android:id/button1")).click();
	    driver.findElement(AppiumBy.className("android.widget.CheckBox")).click();
	    driver.findElement(By.id("com.androidsample.generalstore:id/btnProceed")).click();   // KEEP THIS — needed to load WebView

	    // Wait for WebView context to be available instead of fixed sleep
	    WebDriverWait ctxWait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    ctxWait.until(d -> {
	        for (String c : driver.getContextHandles()) {
	            if (c.contains("WEBVIEW")) return true;
	        }
	        return false;
	    });

	    // Print available contexts (helpful for debugging)
	    Set<String> contexts = driver.getContextHandles();
	    String webviewContext = null;
	    for (String contextName : contexts) {
	        System.out.println(contextName);
	        if (contextName.contains("WEBVIEW")) {
	            webviewContext = contextName;
	        }
	    }

	    driver.context(webviewContext);   // dynamically use whatever WebView name was found

	    driver.findElement(By.name("q")).sendKeys("Google.com");
	    driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
	    driver.pressKey(new KeyEvent(AndroidKey.BACK));
	    driver.context("NATIVE_APP");
	}
	
}
	


