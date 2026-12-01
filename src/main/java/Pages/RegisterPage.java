package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;

public class RegisterPage extends Base{
    private By startbutton = By.xpath("//*[@class=\"css-s5xdrg\"]//*[@href=\"/register\"]");
    private By firstnamefield = By.xpath("//*[@id=\"firstname\"]");
    private By lastnamefield = By.xpath("//*[@id=\"lastname\"]");
    private By emailfield = By.xpath("//*[@id=\"email\"]");
    private By passwordfield = By.xpath("//*[@name=\"password\"]");
    private By jobtitlefield = By.xpath("//*[@class=\"css-1itq9hi ek82ord0\"]");
    private By creataccountbutton = By.xpath("//*[@class=\"css-12g3p01 ezfki8j0\"]");

    private By signupmanullybutton = By.xpath("//*[@class=\"css-110f84v ezfki8j0\"]");

    private By assertinfopagelocator = By.xpath("//*[@class=\"css-12119hv exkztdf0\"]");
    private By BirthdateDaydroplist = By.xpath("//*[@class=\"css-1x21pox e1g066lk4\"]//*[@class=\"col-2-lg col-12\"]//*[@class=\" css-1wy0on6\"]");
    private By birthdateDayOption = By.xpath("//*[@class=\" css-1tci6j0\"]/*[@id=\"react-select-2-option-0\"]");
    private By BirthdateMonthdroplist = By.xpath("//*[@class=\"css-1x21pox e1g066lk4\"]//*[@class=\"col-3-lg col-12\"][1]//*[@class=\"css-tjx49 efou2fk0\"]");
    private By birthdateMonthoption = By.xpath("//*[@id=\"react-select-3-option-5\"]");
    private By birthdateYeardroplist = By.xpath("//*[@class=\"css-1x21pox e1g066lk4\"]//*[@class=\"col-3-lg col-12\"][2]//*[@class=\"css-tjx49 efou2fk0\"]");
    private By birthdateYearoption = By.xpath("//*[@id=\"react-select-4-option-17\"]");
    private By genderfield = By.xpath("//*[@class=\"css-3pwpkg\"]/*[@class=\"css-1t6kodx e1kea1u62\"][2]");
    private By nationaldroplist = By.xpath("//*[@id=\"general-info-form\"]/*[@class=\"section-validation-error css-6hend0 e1v1l3u10\"][1]//*[@class=\"css-rpi6b5 e1g066lk4\"][2]//*[@class=\"css-tjx49 efou2fk0\"]");
    private By nationaloption = By.xpath("//*[@id=\"react-select-5-option-41\"]");
    private By citydroplist = By.xpath("//*[@id=\"react-select-7-input\"]");
    private By cityoption = By.xpath("//*[@id=\"react-select-7-option-5\"]");
    private By areadroplist =By.xpath("//*[@id=\"react-select-8-input\"]");
    private By areaoption = By.xpath("//*[@id=\"react-select-8-option-13\"]");
    private By phonenumberfield = By.xpath("//*[@name=\"primaryPhone\"]");
    private By containuebutton = By.xpath("//*[@type=\"button\"]");

    private By asserteducationpagelocator = By.xpath("//*[@class=\"css-12119hv exkztdf0\"]/p");
    private By eduLevel = By.xpath("//*[@id=\"education-form\"]/div[1]/div[1]/div[1]");
    private By studyfield = By.xpath("//*[@class=\"css-1a96k50 ek82ord0\"]");
    private By uniField = By.xpath("//*[@id=\"react-select-16-input\"]");
    private By uniFieldoption = By.xpath("//*[@id=\"react-select-16-option-0\"]");
    private By graduationYeardroplist = By.xpath("//*[@id=\"react-select-17-input\"]");
    private By graduationYearoption = By.xpath("//*[@id=\"react-select-17-option-13\"]");
    private By gradedroplist = By.xpath("//*[@id=\"react-select-18-input\"]");
    private By gradeoption = By.xpath("//*[@id=\"react-select-18-option-1\"]");
    private By eduContainuebutton = By.xpath("//*[@class=\"css-2dg8nw ezfki8j0\"]");

    private By assertexperiancepage = By.xpath("//*[@class=\"css-15yw7ce\"]");
    private By yearsofexperiance = By.xpath("//*[@id=\"react-select-19-input\"]");
    private By yearsofexperianceoptions = By.xpath("//*[@id=\"react-select-19-option-5\"]");
    private By experianceJobTitleField = By.xpath("//*[@name=\"jobTitle\"]");
    private By companyname = By.xpath("//*[@name=\"companyName\"]");
    private By companyoptions =By.xpath("//*[@class=\"css-wg95tm epb9wcb3\"]//*[@class=\"css-yf6zna epb9wcb2\"][1]");
    private By jobcategory = By.xpath("//*[@id=\"react-select-20-input\"]");
    private By jobcategoryoptions = By.xpath("//*[@id=\"react-select-20-option-17\"]");
    private By experiancetype = By.xpath("//*[@data-field=\"experienceType\"]//*[@tabindex=\"0\"][1]");
    private By startworkmonth = By.xpath("//*[@id=\"react-select-21-input\"]");
    private By startworkmonthoptions = By.xpath("//*[@id=\"react-select-21-option-4\"]");
    private By startworkyear = By.xpath("//*[@id=\"react-select-22-input\"]");
    private By startworkyearoptions = By.xpath("//*[@id=\"react-select-22-option-2\"]");
    private By currentywork = By.xpath("//*[@class=\"css-hx5gx4\"]");
    private By savebutton = By.xpath("//*[@name=\"Save_Work_Experience\"]");

    private By experianceContinueButton = By.xpath("//*[@class=\"css-2dg8nw ezfki8j0\"]");

    private By language = By.xpath("//*[@id=\"react-select-25-input\"]");
    private By languageOptions = By.xpath("//*[@id=\"react-select-25-option-9\"]");
    private By proficient = By.xpath("//*[@id=\"react-select-26-input\"]");
    private By proficientOptions = By.xpath("//*[@id=\"react-select-26-option-3\"]");
    private By addButton = By.xpath("//*[@class=\"css-ksyb00 ezfki8j0\"]");
    private By skills = By.xpath("//*[@id=\"react-select-27-input\"]");
    private By skillsoption1 = By.xpath("//*[@id=\"react-select-27-option-0\"]");
    private By skillsoption2 = By.xpath("//*[@id=\"react-select-27-option-1\"]");

    private By assertCarrerInterest = By.xpath("//*[@class=\"css-15yw7ce\"]");
    private By careerLevel = By.xpath("//*[@name=\"careerLevel\"]//*[@class=\"css-1dy69p2 eequ2uf0\"][2]");
    private By workType = By.xpath("//div//*[@name=\"workTypes\"][1]");
    private By workPlace = By.xpath("//div//*[@name=\"workplaces\"][2]");
    private By interestJobCategory = By.xpath("//*[@id=\"react-select-28-input\"]");
    private By interestjobcategoryoption = By.xpath("//*[@id=\"react-select-28-option-2\"]");
    private By minSalary = By.xpath("//*[@name=\"minimumSalary\"]");
    private By getStartedButton = By.xpath("//*[@class=\"css-pkb4uu ezfki8j0\"]");



    public RegisterPage(WebDriver driver) {
        super(driver);
    }
    public void clickOnStartButton(){
        click(startbutton);
    }
    public void enterFirstName(String fname){
        sendkeys(firstnamefield,fname);
    }
    public void enterLastName(String lname){
        sendkeys(lastnamefield,lname);
    }
    public void enterEmail(String email){
        sendkeys(emailfield,email);
    }
    public void enterPassword(String password){
        sendkeys(passwordfield,password);
    }
    public void enterJobTitle(String job){
        sendkeys(jobtitlefield,job);
    }
    public void clickOnCreateAccount(){
        click(creataccountbutton);

    }
    public void signupManually(){
        click(signupmanullybutton);
    }
    public WebElement assertInfoPage(){
        return driver.findElement(assertinfopagelocator);
    }
    public void enterDayOfBDay(){
        waitUntilElementBeClickable(BirthdateDaydroplist);
        click(BirthdateDaydroplist);
        waitUntilElementBeVisible(birthdateDayOption);
        click(birthdateDayOption);
    }
    public void enterMonthOfBDate(){
        click(BirthdateMonthdroplist);
        waitUntilElementBeVisible(birthdateMonthoption);
        click(birthdateMonthoption);
    }
    public void enterYearOfBDate(){
        click(birthdateYeardroplist);
        waitUntilElementBeVisible(birthdateYearoption);
        click(birthdateYearoption);
    }
    public void selectGender(){
        click(genderfield);
    }
    public void enterNational(){
        click(nationaldroplist);
        waitUntilElementBeVisible(nationaloption);
        click(nationaloption);
    }
    public void enterCity(){
        click(citydroplist);
        waitUntilElementBeVisible(cityoption);
        click(cityoption);
    }
    public void enterArea(){
        click(areadroplist);
        waitUntilElementBeVisible(areaoption);
        click(areaoption);
    }
    public void enterPhoneNumber(String number){
        sendkeys(phonenumberfield,number);
    }
    public void clickContainueButton(){
        click(containuebutton);
    }
    public WebElement assertEducationPage(){
        return driver.findElement(asserteducationpagelocator);
    }
    public void selectEduLevel(){
        waitUntilElementBeVisible(eduLevel);
        waitUntilElementBeClickable(eduLevel);
        click(eduLevel);
    }
    public void enterStudyFields(String fields){
        sendkeys(studyfield,fields);
    }
    public void enterUniversity(String uni){
        waitUntilElementBeClickable(uniField);
        click(uniField);
        sendkeys(uniField,uni);
        waitUntilElementBeVisible(uniFieldoption);
        click(uniFieldoption);


    }
    public void enterDgreeYear(){

        click(graduationYeardroplist);
       waitUntilElementBeVisible(graduationYearoption);
       click(graduationYearoption);


    }
    public void enterGrade(){
        click(gradedroplist);
        waitUntilElementBeVisible(gradeoption);
        click(gradeoption);
    }
    public void clickEduContinue(){
        click(eduContainuebutton);
    }
    public WebElement assetexperiance(){
        return driver.findElement(assertexperiancepage);
    }
    public void enterExperianceYears(){
        waitUntilElementBeClickable(yearsofexperiance);
        click(yearsofexperiance);
        waitUntilElementBeVisible(yearsofexperianceoptions);
        click(yearsofexperianceoptions);
    }
    public void enterJobData(String title,String company){
        sendkeys(experianceJobTitleField,title);
        sendkeys(companyname,company);
        waitUntilElementBeVisible(companyoptions);
        click(companyoptions);
    }
    public void enterJobCategory(){
        click(jobcategory);
        waitUntilElementBeVisible(jobcategoryoptions);
        click(jobcategoryoptions);
    }
    public void enterExperianceType(){
        click(experiancetype);
    }
    public void enterJobYear(){
        click(startworkmonth);
        waitUntilElementBeVisible(startworkmonthoptions);
        click(startworkmonthoptions);
        click(startworkyear);
        waitUntilElementBeVisible(startworkyearoptions);
        click(startworkyearoptions);
    }
    public void checkCurrentlyWork(){
        click(currentywork);
    }
    public void saveButton(){
        click(savebutton);
    }
    public void clickExperianceContinueButton(){
        waitUntilElementBeClickable(experianceContinueButton);
        click(experianceContinueButton);
    }
    public void enterLanguage(){
        waitUntilElementBeClickable(language);
        click(language);
        waitUntilElementBeVisible(languageOptions);
        click(languageOptions);
        click(proficient);
        waitUntilElementBeVisible(proficientOptions);
        click(proficientOptions);
        waitUntilElementBeClickable(addButton);
        click(addButton);
    }
    public void enterSkills(String skill){
        sendkeys(skills,skill);
        waitUntilElementBeVisible(skillsoption1);
        click(skillsoption1);
        sendkeys(skills,skill);
        waitUntilElementBeVisible(skillsoption2);
        click(skillsoption2);
    }
    public WebElement assertInterestPage(){
        return driver.findElement(assertCarrerInterest);
    }
    public void enterInterestCareer(String salary){
       waitUntilElementBeClickable(careerLevel);
        click(careerLevel);
        click(workType);
        click(workPlace);
        click(interestJobCategory);
        waitUntilElementBeVisible(interestjobcategoryoption);
        click(interestjobcategoryoption);
        sendkeys(minSalary,salary);
    }
    public void clickOnGetStartedButton(){
        waitUntilElementBeClickable(getStartedButton);
        click(getStartedButton);
    }

}
