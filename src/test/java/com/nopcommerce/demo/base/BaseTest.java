package com.nopcommerce.demo.base;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class BaseTest extends AbstractTestNGCucumberTests {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public void startDriver() {
        driverThreadLocal.set(new ChromeDriver());
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        getDriver().navigate().to("https://tutorialsninja.com/demo/");
    }

    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public void stopDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            driverThreadLocal.remove();
        }
    }
}
