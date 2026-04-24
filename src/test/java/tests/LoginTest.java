package tests;

import base.BaseTest;
import factory.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import reports.ExtentLogger;
import utilities.ConfigReader;

import java.io.ObjectInputFilter;

public class LoginTest extends BaseTest
{

    @Test
    public void loginTestValid() {

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));


        InventoryPage inventoryPage = new InventoryPage(DriverFactory.getDriver());

        Assert.assertTrue(inventoryPage.isDisplayedBag(), "Landing page not displayed");
    }
    @Test
    public void loginTestInvalid() {

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

        loginPage.login(ConfigReader.get("username"), "wrong_password");

        String actualError = loginPage.getErrorMessage();

        Assert.assertTrue(actualError.contains("Username and password do not match"), "Error message not appearing");
    }
}
