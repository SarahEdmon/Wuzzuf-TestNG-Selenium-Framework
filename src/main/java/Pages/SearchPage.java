package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.Locale;

public class SearchPage extends Base{

    private By serachResult = By.xpath("//*[@class=\"css-1gatmva e1v1l3u10\"]");
    private By jobtitlelocator = By.xpath("//*[@class=\"css-1gatmva e1v1l3u10\"]//*[@class=\"css-m604qf\"]");
    private By numberofresults = By.xpath("//*[@class=\"css-xkh9ud\"]");
    private By filterByPostDate = By.xpath("//*[@class=\"css-18uqayh\"]");
    private By dateOption = By.xpath("//*[@class=\"css-ala0zs\"]//*[@class=\"css-19idom\"][3]");
    private By numberofjobsafterfilter =By.xpath("//*[@class=\"css-xkh9ud\"]");
    private By joblocator = By.xpath("//*[@class=\"css-1gatmva e1v1l3u10\"][1]//*[@class=\"css-m604qf\"]//*[@class=\"css-o171kl\"]");

    public SearchPage(WebDriver driver) {
        super(driver);
    }


    public int resultsSize() {
        return getSize(serachResult);
    }
    public String jobTitle(){
        return getText(jobtitlelocator);
    }
    public WebElement numberOfJobs(){
        waitUntilElementBeVisible(numberofresults);
        return driver.findElement(numberofresults);
    }
    public void filterByDate(){


        click(filterByPostDate);
        click(dateOption);
    }
    public String jobsAfterFilter(){
        return getText(numberofjobsafterfilter);
    }
    public void clickOnJop(){
        click(joblocator);
        //ArrayList<String> tabs =new ArrayList<>(driver.getWindowHandles());
       // driver.switchTo().window(tabs.get(1));
    }
}
