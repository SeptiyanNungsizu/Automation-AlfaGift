package stepdefinitions;

import base.BaseTest;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ItemPage;

import static base.BaseTest.driver;

public class AddNewItem {

    ItemPage itemPage = new ItemPage(driver);

    @Given("user is on the Alfagift dashboard page")
    public void user_berada_di_dashboard() {
        if (driver == null) {
            BaseTest.setup();
            itemPage = new ItemPage(driver);
        }
        itemPage.validateOnDashboard();
    }

    @When("user searches for product {string} in search bar")
    public void user_mencari_produk(String product) {
        itemPage.clickSearchBar(product);

        itemPage.clickSuggestion(product);
    }

    @And("user selects search suggestion {string}")
    public void clickSuggestion(String suggestionText) {
        itemPage.clickSuggestion(suggestionText);
    }

    @When("user adds product to cart")
    public void user_menambahkan_produk_ke_keranjang() {
        itemPage.addProductToCart("Me-O");
        itemPage.addProductToCart("Whiskas");
    }

    @Then("user clicks the cart icon to verify products")
    public void goToCart() {
        itemPage.goToCart();
    }
}