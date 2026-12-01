package Test;

import Pages.*;
import com.github.javafaker.Faker;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCycle extends TestBase{
    RegisterPage register;
    HomePage home;
    SearchPage search;
    JobPage job;
    ProfilePage profile;
    static Faker fake= new Faker();
    SoftAssert soft;

    public static String correctEmail;
    public static String correctPassword;

    @Test
    public void test() throws InterruptedException {
        reportTest = report.createTest("Type Your Test Case");

        correctEmail = fake.internet().safeEmailAddress();
        correctPassword = fake.internet().password();

        register = new RegisterPage(driver);
        home = new HomePage(driver);
        search = new SearchPage(driver);
        job = new JobPage(driver);
        profile = new ProfilePage(driver);
        soft = new SoftAssert();


        register.clickOnStartButton();
        register.enterFirstName(fake.name().firstName());
        register.enterLastName(fake.name().lastName());
        register.enterEmail(correctEmail);
        register.enterPassword(correctPassword);
        register.enterJobTitle(fake.job().title());
        Thread.sleep(1500);
        register.clickOnCreateAccount();
        register.signupManually();
        soft.assertTrue(register.assertInfoPage().isDisplayed(), "not info page");
        register.enterDayOfBDay();
        register.enterMonthOfBDate();
        register.enterYearOfBDate();
        register.selectGender();
        register.enterNational();
        register.enterCity();
        register.enterArea();
        register.enterPhoneNumber("01000010001");
        register.clickContainueButton();
        soft.assertTrue(register.assertEducationPage().isDisplayed(), "not the education page");
        register.selectEduLevel();
        register.enterStudyFields("computer science ");
        register.enterUniversity("ain");
        register.enterDgreeYear();
        register.enterGrade();
        register.clickEduContinue();
        soft.assertTrue(register.assetexperiance().isDisplayed(), "not correct page ");
        register.enterExperianceYears();
        register.enterJobData(fake.job().title(), "test");
        register.enterJobCategory();
        register.enterExperianceType();
        register.enterJobYear();
        register.checkCurrentlyWork();
        register.saveButton();
        Thread.sleep(2000);
        register.clickExperianceContinueButton();
        register.enterLanguage();
        try {
            register.enterSkills("test");
        }catch (Exception e) {
            e.printStackTrace();
        }

        register.clickExperianceContinueButton();
        soft.assertTrue(register.assertInterestPage().isDisplayed());
        register.enterInterestCareer("20000");
        register.clickExperianceContinueButton();
        register.clickOnGetStartedButton();

        home.search("Software Engineer");

        for(int i=0;i<=search.resultsSize();i++){
            soft.assertTrue(search.jobTitle().contains("Software Engineer"),"not correct search");
        }

        soft.assertTrue(search.numberOfJobs().isDisplayed(),"number of jobs is not displayed");
        search.filterByDate();
        System.out.println("Number of products after filter is "+search.jobsAfterFilter());
        Thread.sleep(2000);
        try {
            search.clickOnJop();
        }catch (Exception e) {
            e.printStackTrace();
        }

        job.clickApplay();
        soft.assertTrue(job.assertSavedJob().isDisplayed(),"job is not saved");
        try {
            profile.deleteAccount();
        }catch (Exception e) {
            e.printStackTrace();
        }

        soft.assertTrue(profile.assertDeleteAction().isDisplayed(),"Account is not deleted");



        soft.assertAll();
    }
}
