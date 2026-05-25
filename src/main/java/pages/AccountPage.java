package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage {

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public AccountPage open() {
        return this;
    }

    @Override
    public AccountPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[@class='module-title-text']")));
        return this;
    }

    public String getAccountName() {
        return driver.findElement(
                By.xpath("//h2[@class='module-title-text']")).getText();
    }
}
