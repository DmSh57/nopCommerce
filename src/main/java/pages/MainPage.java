package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class MainPage extends BasePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public MainPage open() {
        log.info("Opening mainPage");
        return this;
    }

    @Override
    public MainPage isPageOpened() {
        log.info("Waiting openinf mainPage");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toolbar")));
        return this;
    }

    public AddAccountPage openNewAccountPage() {
        log.info("Opening AccountPage");
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView");
        return new AddAccountPage(driver);
    }

    public AddContactPage openNewContactPage() {
        log.info("Opening ContactPage");
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView");
        return new AddContactPage(driver);
    }
}