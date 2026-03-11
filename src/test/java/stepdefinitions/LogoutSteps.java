package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LogoutPage;

public class LogoutSteps {

    LogoutPage logoutPage = new LogoutPage();

    @Given("user is logged in and on the dashboard page")
    public void userBeradaDiHalamanBeranda() {
        logoutPage.isDashboardDisplayed();
    }

    @When("user clicks profile icon")
    public void clickIconProfil() {
        logoutPage.clickIconProfil();
    }

    @And("user clicks logout button")
    public void clickTombolKeluar() {
        logoutPage.scrollToKeluarAndClick();
    }

    @And("user confirms logout")
    public void konfirmasiKeluar() {
        logoutPage.konfirmasiKeluar();
    }

    @Then("user successfully logs out and returns to login page")
    public void verifikasiLogout() {
        Assert.assertTrue(logoutPage.isLoginPageDisplayed(), "Login page is not displayed after logout");
    }
}
