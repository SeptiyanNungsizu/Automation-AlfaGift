package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("user is on the login page")
    public void isLoginPageDisplayed() {
        loginPage.isLoginPageDisplayed();
    }

    @When("user clicks the login button")
    public void clickLogin() {
        loginPage.clickMasuk();
    }

    @And("user inputs password {string}")
    public void inputPassword(String password) {
        loginPage.inputPassword(password);
    }

    @And("user clicks next")
    public void clickNext() {
        loginPage.clickNext();
    }

    @Then("user is successfully logged in and dashboard page is displayed")
    public void verifikasiDashboard() {
        Assert.assertTrue(loginPage.isDashboardDisplayed(), "Dashboard page is not displayed after login");
    }
}