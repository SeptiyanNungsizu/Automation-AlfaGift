package pages;

import base.BaseTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutPage extends BaseTest {

    By iconProfil = By.id("com.alfamart.alfagift:id/clickable_account");

    By btnKeluar = By.xpath("//android.widget.TextView[@text='Keluar']");

    By btnKonfirmasiKeluar = By.xpath("//android.widget.TextView[@resource-id='com.alfamart.alfagift:id/tv_name' and @text='Lanjut Keluar']");

    By btnMasuk = By.xpath("//android.widget.TextView[@text='Masuk']");

    By dashboardElement = By.id("com.alfamart.alfagift:id/bottom_navigation");

    public boolean isDashboardDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(dashboardElement)
        ).isDisplayed();
    }

    public void clickIconProfil() {
        driver.findElement(iconProfil).click();
    }

    public void scrollToKeluarAndClick() {
        driver.findElement(AppiumBy.androidUIAutomator(
            "new UiScrollable(new UiSelector().scrollable(true))" +
                    ".scrollIntoView(new UiSelector().resourceId(\"com.alfamart.alfagift:id/tv_label\"))"
        ));
        driver.findElement(btnKeluar).click();
    }

    public void konfirmasiKeluar() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(btnKonfirmasiKeluar).click();
    }

    public boolean isLoginPageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(btnMasuk)
        ).isDisplayed();
    }
}
