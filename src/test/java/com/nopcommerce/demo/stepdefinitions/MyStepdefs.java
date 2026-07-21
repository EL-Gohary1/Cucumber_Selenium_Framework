package com.nopcommerce.demo.stepdefinitions;

import com.nopcommerce.demo.pages.HomePage;
import com.nopcommerce.demo.pages.UserRegistrationPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.nopcommerce.demo.base.BaseTest.getDriver;

public class MyStepdefs {

    HomePage homePage;
    UserRegistrationPage userRegistrationPage;

    @Given("the user in the home page")
    public void theUserInTheHomePage() {
        homePage = new HomePage(getDriver());
    }

    @When("i click on register link")
    public void iClickOnRegisterLink() {
        homePage.clickRegisterLink();
    }

    @And("i entered the user data")
    public void iEnteredTheUserData() {
        userRegistrationPage = new UserRegistrationPage(getDriver());
        userRegistrationPage.userRegistration("ahmed","mohamed","ahmedmohamed123456@gmail.com","01111111111","123456789","123456789");

    }

    @Then("the registration page displayed successfully")
    public void theRegistrationPageDisplayedSuccessfully() throws InterruptedException {
        Thread.sleep(2000);    }
}
