package MobileAutomation.AndroidAutomation;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class ScrollGesture extends BaseTest{
	@Test
	
	public void scrollGesture() throws InterruptedException {
		
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));
        
       
	}
}


