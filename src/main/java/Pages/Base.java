package Pages;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Base {
    WebDriver driver;
    protected WebDriverWait wait;
    Faker fake = new Faker();
    Actions action;

    public Base(WebDriver driver){
        this.driver= driver;
        PageFactory.initElements(driver,this);
    }
    protected void click(By by){
        action = new Actions(driver);
        action.moveToElement(driver.findElement(by)).perform();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(by));
        driver.findElement(by).click();
    }
    protected void sendkeys(By by, String text){
        driver.findElement(by).sendKeys(text);
    }
    protected String getText(By by){
        return driver.findElement(by).getText();
    }
    protected int getSize(By by){
        return driver.findElements(by).size();
    }

    public void waitUntilElementBeClickable(By by){
        wait = new WebDriverWait(driver, Duration.ofSeconds(90));
        wait.until(ExpectedConditions.elementToBeClickable(by));
    }
    public void waitUntilElementBeVisible(By by){
        wait = new WebDriverWait(driver, Duration.ofSeconds(90));
        wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }
    public void arrowDown(By by){
        Actions actions = new Actions(driver);
        actions.sendKeys(driver.findElement(by), Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();
    }
    protected void selectRandomOption(By select, By option,int min) {
        int options = driver.findElements(option).size();
        int random = fake.number().numberBetween(min,options+1);
        Select selection = new Select(driver.findElement(select));
        selection.selectByIndex(random);
    }

}
