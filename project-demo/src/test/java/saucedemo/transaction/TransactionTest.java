package saucedemo.transaction;

import saucedemo.core.BaseTest;
import saucedemo.core.DriverManager;
import org.example.login.LoginPage;
import org.example.login.HomePage;
import org.example.login.Transaction;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import org.testng.Assert;

public class TransactionTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void transactionSuccess() {
        WebDriver driver = DriverManager.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        Transaction transaction = new Transaction(driver);
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password")); // ini diambil dari login test
        homePage.addToCart(); // ini diambil dari home page
        transaction.submitTransaction(); // ini diambil dari transaction
        transaction.verifySuccessTransaction();
    }
}
