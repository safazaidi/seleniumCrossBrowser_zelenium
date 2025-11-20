package testCases;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class ExecuteTestZaleniumFireFox2 {
	
	@Test
	public void loginToAPP2() throws InterruptedException, MalformedURLException {
		System.out.println("Thread wish is running" +Thread.currentThread().getId());
		
		DesiredCapabilities cap = new DesiredCapabilities();
		cap.setBrowserName("firefox");

		
		WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);

        driver.get("https://www.sephora.fr/");
        driver.manage().window().maximize();

        Thread.sleep(3000);

        System.out.println(driver.getTitle());
        driver.quit();
	}

}
