package poc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import saucedemopom.Base;

public class ProductsPage extends Base {
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    By frmProductsHeader = By.className("app_logo");
    By imgShoppingCart = By.className("shopping_cart_link");
    By lblShoppingCartItems = By.xpath("//a[@class='shopping_cart_link']/child::span[@data-test='shopping-cart-badge']");
    By btnMenu = By.xpath("//button[@id='react-burger-menu-btn']");
    By frmMenuvisible = By.xpath("//div[@id='menu_button_container']//div[@aria-hidden='false']");
    By frmMenuNotvisible = By.xpath("//div[@id=\"menu_button_container\"]//div[@aria-hidden='true']");
    By lnkItem4Img = By.xpath("//a[@id='item_4_img_link']");
    By lnkItem4Tile = By.xpath("//a[@id='item_4_title_link']");
    By lblItem4Description = By.xpath("//a[@data-test='item-4-title-link']/following-sibling::div[@data-test='inventory-item-desc']");
    By lblItem4Price = By.xpath("(//div[@data-test='inventory-item'])[1]//div[@data-test='inventory-item-price']");
    By btnItem4Add = By.xpath("//*[@id='add-to-cart-sauce-labs-backpack']");
    By btnItem4Remove = By.xpath("//*[@id='remove-sauce-labs-backpack']");


    public boolean isUserLogged(){
        return isElementDisplayed(frmProductsHeader);
    }

    public boolean burgerMenuvisible(){
        click(btnMenu);
        return isElementDisplayed(frmMenuvisible);
    }

    public boolean burgerMenuNotvisible(){
        return isElementDisplayed(frmMenuNotvisible);
    }

    public void shoppingCartLink(){
        click(imgShoppingCart);
    }
}
