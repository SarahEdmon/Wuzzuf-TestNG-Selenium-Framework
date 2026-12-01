package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JobPage extends Base{
    private By gotitButton = By.xpath("//*[@class=\"css-tjo4qw\"]/button");
    private By applyButton = By.xpath("//*[@class=\"css-1m0yk35 ezfki8j0\"]");
    private By saveandapplylaterButton = By.xpath("//*[@class=\"css-17magmd ezfki8j0\"]");
    private By savedjob = By.xpath("//*[@class=\"css-2vkjbx e744ua62\"]");

    public JobPage(WebDriver driver) {
        super(driver);
    }
    public void clickApplay(){
        click(gotitButton);
        waitUntilElementBeVisible(applyButton);
        click(applyButton);
        waitUntilElementBeVisible(saveandapplylaterButton);
        click(saveandapplylaterButton);
    }
    public WebElement assertSavedJob(){
        waitUntilElementBeVisible(savedjob);
        return driver.findElement(savedjob);
    }
}
