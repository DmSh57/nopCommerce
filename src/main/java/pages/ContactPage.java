package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ContactPage extends BasePage {

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public ContactPage open() {
        return this;
    }

    @Override
    public ContactPage isPageOpened() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h2")));
        return this;
    }

    public String getContactName() {
        return driver.findElement(By.tagName("h2")).getText();
    }
}
