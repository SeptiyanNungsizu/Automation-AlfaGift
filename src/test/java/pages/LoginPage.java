package pages;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BaseTest {

    By btnMasuk = By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[3]/android.view.View[8]/android.view.View[3]/android.widget.Button");

    By passwordField = By.xpath("//android.widget.EditText");

    By btnNext = By.xpath("(//android.widget.TextView[@text='Masuk'])[2]");

    By dashboardElement = By.id("com.alfamart.alfagift:id/rv_section");


    public boolean isLoginPageDisplayed() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(btnMasuk)
        ).isDisplayed();
    }

    public void clickMasuk() {
        driver.findElement(btnMasuk).click();
    }

    public void inputPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickNext() {
        driver.findElement(btnNext).click();
    }

    public boolean isDashboardDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(dashboardElement)
        ).isDisplayed();
    }
}