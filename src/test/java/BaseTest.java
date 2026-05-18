import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;

public class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected MainPage mainPage;
    protected AddAccountPage addAccountPage;
    protected AccountPage accountPage;
    protected AddContactPage addContactPage;
    protected ContactPage contactPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);
        addAccountPage = new AddAccountPage(driver);
        accountPage = new AccountPage(driver);
        addContactPage = new AddContactPage(driver);
        contactPage = new ContactPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}