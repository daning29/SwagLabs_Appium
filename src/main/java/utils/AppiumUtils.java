package main.java.utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.Properties;

public class AppiumUtils {
    public AppiumDriverLocalService service;
    Properties prop = new Properties();

    // This method starts the Appium server with the specified IP address and port.
    public  AppiumDriverLocalService startAppiumServer(String ipAddress, int port){
        service = new AppiumServiceBuilder().withIPAddress(ipAddress).usingPort(port).build();
        service.start();
        return service;
    }

    public void run_app(AndroidDriver driver, String appId, String appPackage) {
        driver.executeScript("mobile: startActivity", ImmutableMap.of("intent", "" + appId + "/" + appPackage + ""));
    }
    // this method retrieves global data from a properties file
    public  Properties getGlobalData() throws IOException {
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/data.properties");
        prop.load(fis);
        return prop;
    }

    // this method sets global data in the properties file
    public Properties setGlobalData(String key, String value) throws IOException {
        getGlobalData();
        FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir") + "/src/main/resources/data.properties");
        prop.setProperty(key,value);
        prop.store(fos, "Update Value Global Variable");
        return prop;
    }

    // This Method creates an explicit wait for the AndroidDriver with a timeout of 30 seconds.
    public WebDriverWait explicityWait(AndroidDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void pressBackUntilElementAppears(WebElement element, AndroidDriver driver) {
        while (true) {
            try {
                if (element.isDisplayed()) {
                    break;
                }
            } catch (NoSuchElementException e) {
                // Tangani pengecualian ketika tidak ada element yang didapat
                driver.navigate().back();

            } catch (Exception e) {
                // Tangani pengecualian lain seperti TimeoutException
                driver.navigate().back();
            }
        }
    }

    public void swipeFunction(AndroidDriver driver, WebElement ele, String direction){
        Point location = ele.getLocation();
        Dimension size = ele.getSize();

        int left = location.getX();
        int top = location.getY();
        int width = size.getWidth();
        int height = size.getHeight();

        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                "left", left, "top", top, "width", width, "height", height,
                "direction", direction,
                "percent", 1
        ));
    }
    public void takeScreenshot(AndroidDriver driver, String attachmentName) {
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment(attachmentName, new ByteArrayInputStream(screenshot));
    }

    // Metode ini digunakan untuk scroll dan memilih opsi dropdown berdasarkan teks yang diberikan
    public WebElement scrollByText(AndroidDriver driver, String type) {
        try {
            WebElement element = driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + type + "\"))"
                    )
            );
            return element;
        } catch (Exception e) {
            throw new RuntimeException("Option '" + type + "' not found.", e);
        }
    }
}