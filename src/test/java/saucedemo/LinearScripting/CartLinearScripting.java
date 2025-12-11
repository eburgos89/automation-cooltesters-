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

public class CartLinearScripting {

    @Test
    public void test001(){
        // Validar el carrito cuando se agrega un producto

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);

        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@data-test='username']")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@data-test='password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//*[@data-test=\"login-button\"]")).click();

        //Explicit Wait - Relacionada a un objeto especifico
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));

        driver.findElement(By.xpath("//button[@data-test=\"add-to-cart-sauce-labs-backpack\"]")).click();
        boolean isCarritoBadge = driver.findElement(By.xpath(" //span[@data-test=\"shopping-cart-badge\"]")).isDisplayed();

        Assert.assertTrue(isCarritoBadge, "validar la bandera del carrito cuando se agregan productos");
        driver.close();
    }

    @Test
    public void test002(){
        // Validar el carrito cuando se borran los productos

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);

        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@data-test='username']")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@data-test='password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//*[@data-test=\"login-button\"]")).click();

        //Explicit Wait - Relacionada a un objeto especifico
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));

        driver.findElement(By.xpath("//button[@data-test=\"add-to-cart-sauce-labs-backpack\"]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        driver.findElement(By.xpath("//a[@data-test=\"shopping-cart-link\"]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));
        driver.findElement(By.xpath("//button[@data-test=\"remove-sauce-labs-backpack\"]")).click();

        boolean isCarritoBadge;
        try{
            isCarritoBadge = driver.findElement(By.xpath(" //span[@data-test=\"shopping-cart-badge\"]")).isDisplayed();
        }catch (Exception e){
            isCarritoBadge = false;
        }
        Assert.assertFalse(isCarritoBadge, "Validar si el contador del carrito esta visible");

        driver.close();

    }

    @Test
    public void test003(){
        // Validar carrito checkout

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--incognito");
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);

        String expectedResult = "Your order has been dispatched, and will arrive just as fast as the pony can get there!";

        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.xpath("//input[@data-test='username']")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@data-test='password']")).sendKeys("secret_sauce");
        driver.findElement(By.xpath("//*[@data-test=\"login-button\"]")).click();

        //Explicit Wait - Relacionada a un objeto especifico
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));

        driver.findElement(By.xpath("//button[@data-test=\"add-to-cart-sauce-labs-backpack\"]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        driver.findElement(By.xpath("//a[@data-test=\"shopping-cart-link\"]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));
        driver.findElement(By.xpath("//button[@data-test=\"checkout\"]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));
        driver.findElement(By.xpath("//input[@data-test='firstName']")).sendKeys("Eduardo");
        driver.findElement(By.xpath("//input[@data-test='lastName']")).sendKeys("Eduardo");
        driver.findElement(By.xpath("//input[@data-test='postalCode']")).sendKeys("12345");
        driver.findElement(By.xpath("//input[@data-test=\"continue\"]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));
        driver.findElement(By.xpath("//button[@data-test=\"finish\"]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("app_logo")));
        String actualResult = driver.findElement(By.xpath("//div[@data-test=\"complete-text\"]")).getText();
        Assert.assertEquals(actualResult, expectedResult, "Comparar texto de compra exitosa");

        driver.close();

    }
}
