package saucedemo;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import poc.LoginPage;
import poc.ProductsPage;
import saucedemopom.Base;
import saucedemopom.GlobalVarables;

public class ProductsPOM {
    WebDriver driver;
    Base base;
    LoginPage loginPage;
    ProductsPage productsPage;
    String validUser, validPwd, invalidUser, lockedUser, problemUser;

    @BeforeTest
    public void beforetest(){
        base = new Base(driver);
        driver = base.setupChromedriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);

        //Get test data
        validUser = base.getJSONValue("LoginData","validUser","username");
        invalidUser = base.getJSONValue("LoginData","invalidUser","username");
        validPwd = base.getJSONValue("LoginData","validUser","password");
        lockedUser = base.getJSONValue("LoginData","lockedUser","username");
        problemUser = base.getJSONValue("LoginData","problemUser","username");

    }

    @AfterTest
    public void afterTest(){
        base.driverClose();
    }

    @Test
    public void test001(){
        /*
        Validate Burger Menu is visible after click
         */
        base.launchBrowser(GlobalVarables.SAUCE_URL);
        loginPage.loginSauce(validUser,validPwd);
        //productsPage.burgerMenuvisible();
        Assert.assertTrue(productsPage.burgerMenuvisible());
    }

    @Test
    public void test002(){
        /*
        Validate Burger Menu is not visible before click
         */
        base.launchBrowser(GlobalVarables.SAUCE_URL);
        loginPage.loginSauce(validUser,validPwd);
        Assert.assertTrue(productsPage.burgerMenuNotvisible());
    }


}
