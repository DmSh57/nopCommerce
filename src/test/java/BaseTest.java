import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;
import step.AccountStep;
import step.ContactStep;
import step.LoginStep;

@Log4j2
public class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected MainPage mainPage;
    protected AddAccountPage addAccountPage;
    protected AccountPage accountPage;
    protected AddContactPage addContactPage;
    protected ContactPage contactPage;
    protected LoginStep loginStep;
    protected AccountStep accountStep;
    protected ContactStep contactStep;

    @BeforeMethod
    public void setUp() {
        log.info("Starting test");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);
        addAccountPage = new AddAccountPage(driver);
        accountPage = new AccountPage(driver);
        addContactPage = new AddContactPage(driver);
        contactPage = new ContactPage(driver);
        loginStep = new LoginStep(driver);
        accountStep = new AccountStep(driver);
        contactStep = new ContactStep(driver);
    }

    @AfterMethod
    public void tearDown() {
        log.info("Closing browser");
        driver.quit();
    }
}