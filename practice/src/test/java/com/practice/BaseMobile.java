package com.practice;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseMobile {

    private AppiumDriverLocalService service;
    protected AndroidDriver driver;
    protected final Logger log = LoggerFactory.getLogger(this.getClass());

    @BeforeClass
    public void startAppiumServer() throws MalformedURLException {
        service = new AppiumServiceBuilder()
                .usingPort(4723)
                .usingDriverExecutable(new File("C:\\Program Files\\nodejs\\node.exe"))
                .withAppiumJS(new File("C:\\Users\\pawan\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1")
                .withArgument(GeneralServerFlag.SESSION_OVERRIDE)
                .withArgument(() -> "--base-path", "/wd/hub")
                .build();

        service.start();
        System.out.println("✅ Appium server started at: " + service.getUrl());

        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554")
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setApp("C:\\Users\\pawan\\IdeaProjects\\practice\\src\\main\\resources\\General-Store.apk");
//              .setAppPackage("com.example.yourapp");
//              .setAppActivity("com.example.yourapp.MainActivity");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
        System.out.println("✅ App launched!");

    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🛑 Driver closed.");
        }

        if (service != null && service.isRunning()) {
            service.stop();
            System.out.println("🛑 Appium server stopped.");
        }
    }
    public void waitUntil(WebElement loc){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(loc));
    }
}
