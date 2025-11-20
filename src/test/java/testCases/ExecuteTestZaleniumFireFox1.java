package testCases;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class ExecuteTestZaleniumFireFox1 {

    @Test
    public void loginToAPP2() throws MalformedURLException, InterruptedException {
        System.out.println("Thread wish is running " + Thread.currentThread().getId());

        FirefoxOptions options = new FirefoxOptions();

        WebDriver driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options);

        driver.get("https://www.sephora.fr/");
        driver.manage().window().maximize();

        Thread.sleep(3000);

        System.out.println(driver.getTitle());
        driver.quit();
    }
}
