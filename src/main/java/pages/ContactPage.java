package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactPage extends BasePage {

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    public String getContactName() {
        return driver.findElement(By.tagName("h2")).getText();
    }
}
