package base;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;
import java.time.Duration;

public class BaseTest {

    public static AndroidDriver driver;

    public static void setup() {

        try {

            DesiredCapabilities caps = new DesiredCapabilities();

            caps.setCapability("platformName", "Android");
            caps.setCapability("automationName", "UiAutomator2");

            caps.setCapability("deviceName", "Android Device");
            caps.setCapability("udid", "NFWCM7RGPBSO95HY");
            caps.setCapability("appActivity", "com.alfamart.alfagift.ui.component.login.LoginActivity");
            caps.setCapability("appPackage", "com.alfamart.alfagift");

            caps.setCapability("noReset", true);
            caps.setCapability("appium:unicodeKeyboard", false);
            caps.setCapability("appium:resetKeyboard", false);
            caps.setCapability("ignoreHiddenApiPolicyError", true);

            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723"),
                    caps);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}