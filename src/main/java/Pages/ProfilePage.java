package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProfilePage extends Base{

    private By profilebutton = By.xpath("//*[@class=\"css-s5xdrg ed33pyr5\"]");
    private By AccountSitting = By.xpath("//*[@class=\"css-1rnur9v\"]//*[@class=\"css-1nrineq\"][2]//li[1]");
    private By DeleteButton = By.xpath("//*[@class=\"css-14lf7og ezfki8j0\"]");
    private By CheckboxOfDelete = By.xpath("//*[@role=\"dialog\"]//*[@class=\"css-hx5gx4\"]");
    private By DeleteButtonPopup = By.xpath("//*[@role=\"dialog\"]//*[@class=\"css-14lf7og ezfki8j0\"]");
    private By assertDelete = By.xpath("//*[@class=\"css-18nekxb\"]");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }
    public void deleteAccount(){

        click(profilebutton);
        waitUntilElementBeVisible(AccountSitting);
        click(AccountSitting);
        click(DeleteButton);
        waitUntilElementBeVisible(CheckboxOfDelete);
        click(CheckboxOfDelete);
        waitUntilElementBeClickable(DeleteButtonPopup);
        click(DeleteButtonPopup);
    }
    public WebElement assertDeleteAction(){
        return driver.findElement(assertDelete);
    }
}
