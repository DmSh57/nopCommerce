package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public MainPage open() {
        return this;
    }

    @Override
    public MainPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toolbar")));
        return this;
    }

    public AddAccountPage openNewAccountPage() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView");
        return new AddAccountPage(driver);
    }

    public AddContactPage openNewContactPage() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView");
        return new AddContactPage(driver);
    }
}