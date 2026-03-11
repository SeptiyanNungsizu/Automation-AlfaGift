package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ItemPage {
    AndroidDriver driver;
    WebDriverWait wait;

    By searchBarContainer = By.xpath("//android.view.View[@resource-id=\"com.alfamart.alfagift:id/clickable_search\"]");
    By cartIcon = By.id("com.alfamart.alfagift:id/btn_cart");
    By searchBar = By.id ("com.alfamart.alfagift:id/edt_search");

    public ItemPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void validateOnDashboard() {
        wait.until(ExpectedConditions.presenceOfElementLocated(searchBarContainer));    }


    public void clickSearchBar(String text) {
        WebElement dashboardBar = wait.until(ExpectedConditions.elementToBeClickable(searchBarContainer));
        dashboardBar.click();

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar));

        input.click();
        input.clear();
        input.sendKeys(text);
        System.out.println("Text '" + text + "' successfully entered.");
    }

    public void typeSearch(String text) {
        WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(searchBarContainer));
        inputField.sendKeys(text);
    }

    public void clickSuggestion(String suggestionText) {
        By suggestionLocator = By.xpath("//android.widget.TextView[contains(@text, '" + suggestionText + "')]");

        try {
            if (driver.isKeyboardShown()) {
                driver.hideKeyboard();
            }
            WebElement suggestion = wait.until(ExpectedConditions.elementToBeClickable(suggestionLocator));
            suggestion.click();
            System.out.println("Successfully clicked suggestion: " + suggestionText);

        } catch (Exception e) {
            System.out.println("Suggestion not found, trying to press enter");
            driver.executeScript("mobile: performEditorAction", com.google.common.collect.ImmutableMap.of("action", "search"));
        }
    }

    public void addProductToCart(String partialName) {
        String[] xpathAlternatives = {
                "//*[@resource-id='com.alfamart.alfagift:id/container_product'][.//*[contains(@text, '" + partialName.trim() + "')]]//*[@resource-id='com.alfamart.alfagift:id/btn_add_to_cart']",
                "//*[contains(@text, '" + partialName.trim() + "')]/ancestor::android.view.ViewGroup//*[@resource-id='com.alfamart.alfagift:id/btn_add_to_cart']",
                "//*[contains(@text, '" + partialName.trim() + "')]/..//*[@resource-id='com.alfamart.alfagift:id/btn_add_to_cart']"
        };

        boolean isClicked = false;
        
        try {
            if (driver.isKeyboardShown()) { driver.hideKeyboard(); }
            
            for (String xpath : xpathAlternatives) {
                try {
                    WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
                    WebElement cartBtn = shortWait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
                    cartBtn.click();
                    System.out.println("Successfully clicked cart for: " + partialName + " xpath: " + xpath);
                    Thread.sleep(2000);
                    isClicked = true;
                    break;
                } catch (Exception ignored) {
                }
            }
            
            if (!isClicked) {
                throw new RuntimeException("Failed to find add to cart button.");
            }
            
        } catch (Exception e) {
            System.out.println("Failed to find cart button for: " + partialName);
            e.printStackTrace();
            throw new RuntimeException("Failed to add product to cart: " + partialName, e);
        }
    }

    public void goToCart() {
        try {
            if (driver.isKeyboardShown()) {
                driver.hideKeyboard();
            }

            By cartIcon = By.id("com.alfamart.alfagift:id/btn_cart");

            wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        } catch (Exception e) {
            System.out.println("Failed to click cart icon, trying alternative");
            driver.findElement(By.xpath("//android.widget.ImageView[@resource-id='com.alfamart.alfagift:id/iv_cart']")).click();
        }
    }
}