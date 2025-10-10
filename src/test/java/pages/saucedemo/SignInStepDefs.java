package pages.saucedemo;

import io.cucumber.java.en.*;
import utilities.Driver;

public class SignInStepDefs {
    @Given("I am on sauceDemo application")
    public void i_am_on_sauce_demo_application() {
        Driver.getDriver().get(ConfigReader.getProperty("sd_url"));
    }
    @When("I enter standart_user as username")
    public void i_enter_standart_user_as_username() {

    }
    @When("I enter secret_sauce as password")
    public void i_enter_secret_sauce_as_password() {

    }
    @When("I click on sign in button")
    public void i_click_on_sign_in_button() {

    }
    @Then("I should be redirected to Products page")
    public void i_should_be_redirected_to_products_page() {

    }
    @Then("I should see product inventory")
    public void i_should_see_product_inventory() throws InterruptedException {

        Thread.sleep(2000);
        Driver.quitDriver();
    }

}