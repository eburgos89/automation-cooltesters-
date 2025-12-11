package saucedemo.LinearScripting;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class Login {

    //Linear scripting

    @Test
    public void test001(){
          /*
        1- Enter valid username
        2- Enter valid password
        3- click login button
        4- Validate users is logged successfully
         */

        //Set up Chrome Driver
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);


        //Launch browser
        driver.get("https://www.saucedemo.com/");


        //Test Steps
        driver.findElement(By.xpath("//input[@data-test='username']")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@data-test='password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//*[@data-test=\"login-button\"]")).click();

        /*
         Implicit Wait - Relacionado al DOM - para sincronizacion, cada cambio de pantalla
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         */

        //Explicit Wait - Relacionada a un objeto especifico
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));

        /* Find an element by id vs xpath
        boolean isCarritoDisplayed = driver.findElement(By.id("shopping_cart_container")).isDisplayed();
         */
        boolean isCarritoDisplayed = driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]")).isDisplayed();

        //Validation
        Assert.assertTrue(isCarritoDisplayed, "Validate users is logged successfully");

    }
    @Test
    public void test002(){
        /*
        1- Enter invalid username
        2- Enter valid password
        3- click login button
        4- Validate error message
         */

        //Set up Chrome Driver
        String expectedResult = "Epic sadface: Username and password do not match";

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);


        //Launch browser
        driver.get("https://www.saucedemo.com/");


        //Test Steps
        driver.findElement(By.xpath("//input[@data-test='username']")).sendKeys("invalid_user");
        driver.findElement(By.xpath("//input[@data-test='password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//*[@data-test=\"login-button\"]")).click();

        //Get the text from the error message
        String actualResult = driver.findElement(By.xpath("//h3[@data-test=\"error\"]")).getText();
        System.out.println("Error Message: " + actualResult);

        //Validation
        Assert.assertEquals(actualResult, expectedResult, "Validate Error Message");
        //Assert.assertTrue(actualResult.contains(expectedResult), "Validate Error message for invalid user"); // Regular expressions

        driver.close(); //Cerrar ventana
    }
    @Test
    public void test003(){
        // Validar cuando no se mandan valores(empty) en el username y password.

        //Set up chrome driver
        /*
        1 crear objeto chromeOptions usando el constructor de la clase ChromeOptions
        2 librería externa (de io.github.bonigarcia) que facilita el manejo de los drivers de los navegadores
        prepara automáticamente el ChromeDriver correcto para tu navegador
        3 crea el navegador de chrome y la asocia con tu objeto driver, que usas para controlar todo
         */
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);


        String expectedResult = ("Epic sadface: Username is required");

        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@data-test=\"username\"]")).sendKeys("");
        driver.findElement(By.xpath("//input[@data-test=\"password\"]")).sendKeys("");
        driver.findElement(By.xpath("//input[@data-test=\"login-button\"]")).click();

        String actualResult = driver.findElement(By.xpath("//h3[@data-test=\"error\"]")).getText();

        Assert.assertEquals(actualResult, expectedResult, "Validar Resultado Actual vs Resultado Esperado");
    }
    @Test
    public void test004(){
        // Validate lock user is not able to login.
        //Set up chrome

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);


        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@data-test=\"username\"]")).sendKeys("locked_out_user");
        driver.findElement(By.xpath("//input[@data-test=\"password\"]")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//input[@data-test=\"login-button\"]")).click();

        String expectedResult = "Epic sadface: Sorry, this user has been locked out.";
        String actualResult = driver.findElement(By.xpath("//h3[@data-test=\"error\"]")).getText();

        Assert.assertEquals(actualResult, expectedResult, "Validar locked our user");
        driver.close();
    }
    @Test
    public void test005(){
        // Validar que el username no contenga mas de 20 caracters.

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);


        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@data-test=\"username\"]")).sendKeys("performance_glitch_user");
        driver.findElement(By.xpath("//input[@data-test=\"password\"]")).sendKeys("secret_sauce");

        String userCharacters = driver.findElement(By.xpath("//input[@data-test=\"username\"]")).getAttribute("value");
        int userLength = userCharacters.length();
        int maxLength = 20;
        boolean isLengthOk = (userLength <= maxLength);
        Assert.assertTrue(isLengthOk, "Validacion de numero de caracteres");

        //driver.findElement(By.xpath("//input[@data-test=\"login-button\"]")).click();

        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));
        driver.close();
    }
}
