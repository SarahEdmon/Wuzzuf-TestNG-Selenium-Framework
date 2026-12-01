package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends Base{
    private By searchkeyword = By.xpath("//*[@class=\"css-sg52ec e1n2h7jb1\"]");
    private By searchbutton = By.xpath("//*[@class=\"css-1sn5x2o ezfki8j0\"]");


    public HomePage(WebDriver driver) {
        super(driver);
    }
    public void search(String word){
        waitUntilElementBeVisible(searchkeyword);
        waitUntilElementBeClickable(searchkeyword);
        sendkeys(searchkeyword,word);
        waitUntilElementBeClickable(searchbutton);
        click(searchbutton);
    }
}
