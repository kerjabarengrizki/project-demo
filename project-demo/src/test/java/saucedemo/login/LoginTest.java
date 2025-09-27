package saucedemo.login;

import saucedemo.core.BaseTest;
import saucedemo.core.DriverManager;
import saucedemo.core.TestUtils;
import org.example.login.LoginPage;
import org.example.login.BasePage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.Assert;

public class LoginTest extends BaseTest{

    @Test(groups = {"smoke"})
    public void testLogin() {
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
    }

    public void testFailedLogin(){
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        loginPage.login(config.getProperty("failedUser"), config.getProperty("password"));
    }

}
