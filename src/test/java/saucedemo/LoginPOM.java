package saucedemo;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import poc.LoginPage;
import poc.ProductsPage;
import saucedemopom.Base;
import saucedemopom.GlobalVarables;

public class LoginPOM {

    WebDriver driver;
    Base base;
    LoginPage loginPage;
    ProductsPage productsPage;
    String validUser, validPwd, invalidUser, lockedUser, problemUser;

    ExtentReports reports;
    ExtentTest extentTest;

    @BeforeTest
    public void beforeTest(){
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

        //Initialize Reports
        reports = new ExtentReports(GlobalVarables.PATH_EXTENT + "/LoginReport.html");
        extentTest = reports.startTest(this.getClass().getSimpleName());
        reports.addSystemInfo("Selenium Version", "4.20");
        reports.addSystemInfo("Env", "QA");
        reports.addSystemInfo("Regression","Login Page");
    }

    @AfterTest
    public void afterTest(){
        //Driver close
        base.driverClose();
        //Extent Report
        reports.endTest(extentTest);
        reports.flush();
    }

    @Test
    public void test001(){
        /*
        1- Enter valid username
        2- Enter valid password
        3- click login button
        4- Validate users is logged successfully
         */

        // Launch browser
        extentTest.log(LogStatus.INFO,"Test started - Valid user login");
        extentTest.log(LogStatus.INFO, "Open Browser" + extentTest.addScreenCapture(base.takeScreenshot("/test1_sreenshot1")));
        base.launchBrowser(GlobalVarables.SAUCE_URL);
        //Login valid user
        loginPage.loginSauce(validUser, validPwd);
        extentTest.log(LogStatus.INFO, "Send Keys" + extentTest.addScreenCapture(base.takeScreenshot("/test1_sreenshot2")));
        //Validate condition
        Assert.assertTrue(productsPage.isUserLogged(),"Validate user is logged");
        extentTest.log(LogStatus.PASS, "Validate User logged" + extentTest.addScreenCapture(base.takeScreenshot("/test1_screenshot3")));
    }

    @Test
    public void test002(){
        /*
        1- Enter invalid username
        2- Enter valid password
        3- Click login button
        4- Validate error message
         */

        String expectedResult = "Epic sadface: Username and password do not match any user in this service";

        // Launch browser
        extentTest.log(LogStatus.INFO,"Test started - Invalid user login");
        extentTest.log(LogStatus.INFO, "Open Browser" + extentTest.addScreenCapture(base.takeScreenshot("/test2_sreenshot1")));
        base.launchBrowser(GlobalVarables.SAUCE_URL);

        //Login invalid user
        loginPage.loginSauce(invalidUser, validPwd);
        extentTest.log(LogStatus.INFO,"Send Keys" + extentTest.addScreenCapture(base.takeScreenshot("test2_screenshot2")));

        //Validate error message
        Assert.assertTrue(loginPage.validateInvalidUserErrorMessage(expectedResult),"Validate error message");
        extentTest.log(LogStatus.PASS,"Validate Invalid User Error Message"+ extentTest.addScreenCapture(base.takeScreenshot("test2_screenshot3")));
    }
    @Test

    public void test003(){
        /*
        1- Enter lockedOut user
        2- Enter valid password
        3- Click login button
        4- Validate error message
         */
        //Variables
        String expectedResult = "Epic sadface: Sorry, this user has been locked out.";
        //Launch browser
        extentTest.log(LogStatus.INFO,"Test started - LockedOut user");
        extentTest.log(LogStatus.INFO, "Open Browser" + extentTest.addScreenCapture(base.takeScreenshot("/test3_sreenshot1")));
        base.launchBrowser(GlobalVarables.SAUCE_URL);
        //Login User
        loginPage.loginSauce(lockedUser,validPwd);
        extentTest.log(LogStatus.INFO, "Send Keys" + extentTest.addScreenCapture(base.takeScreenshot("/test3_screenshot2")));
        //Validate error msg
        Assert.assertTrue(loginPage.validateInvalidUserErrorMessage(expectedResult),"Validate error msg");
        extentTest.log(LogStatus.PASS, "Validate LockedOut User Error Message" + extentTest.addScreenCapture(base.takeScreenshot("/test3_screenshot3")));
    }
    @Test
    public void test004(){
        /*
        1- Enter lockedOut user
        2- Enter valid password
        3- Click login button
        4- Validate error icon is displayed
         */
        //input[@placeholder='Username']/following-sibling::*[local-name()='svg'][@data-icon='times-circle']
        //Variables
        String expectedResult = "Epic sadface: Sorry, this user has been locked out.";
        //Launch browser
        extentTest.log(LogStatus.INFO,"Test started - locked Out user - Error Icon");
        extentTest.log(LogStatus.INFO, "Open Browser" + extentTest.addScreenCapture(base.takeScreenshot("/test4_sreenshot1")));
        base.launchBrowser(GlobalVarables.SAUCE_URL);
        //Login User
        loginPage.loginSauce(lockedUser,validPwd);
        extentTest.log(LogStatus.INFO, "Send Keys" + extentTest.addScreenCapture(base.takeScreenshot("/test4_screenshot2")));
        //Validate error icon within username input
        Assert.assertTrue(loginPage.isUserErrorIconDisplayed());
        extentTest.log(LogStatus.PASS,"Validate Error Icon is displayed" + extentTest.addScreenCapture(base.takeScreenshot("/test4_screenshot3")));
    }
}
