package pages;

import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public void openNewAccountPage() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView");
    }

    public void openNewContactPage() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView");
    }
}