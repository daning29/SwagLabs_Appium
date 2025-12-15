package main.java.config;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import main.java.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

/**
 * @author Daning Retno Dewi
 * BaseTestAppium class is used to configure the appium server and initialize the "driver" to be used in test files.
 */

public abstract class BaseTestAppium extends AppiumUtils {
    //initialization of public variables
    public AppiumDriverLocalService service;
    public AndroidDriver driver;

    @BeforeClass(alwaysRun = true)
    public void ConfigureAppium() throws IOException, URISyntaxException {
        // initialize ipAddress and port, if not provided from CLI, it will take from globalData data.properties
        String ipAddress = System.getProperty("ipAddress") != null ? System.getProperty("ipAddress") : getGlobalData().getProperty("ipAddress");
        int port = Integer.parseInt(getGlobalData().getProperty("portNumber")); // convert dari String ke Int, karena port tidak menerima String

        // Initialize UiAutomator2Options
        UiAutomator2Options options = new UiAutomator2Options();
        options.setCapability("platformName", getGlobalData().getProperty("platformName"));
        options.setCapability("deviceName", getGlobalData().getProperty("AndroidDeviceName"));
        options.setCapability("udid", getGlobalData().getProperty("udid"));
        options.setCapability("autoGrantPermissions", true);

        // Start appium server
        service = startAppiumServer(ipAddress, port);

        // Set appium server url
        driver = new AndroidDriver(new URI("http://" + ipAddress + ":" + port).toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterClass(alwaysRun = true)
    public void TearDown() {
        driver.quit();
        service.stop();
    }
}
