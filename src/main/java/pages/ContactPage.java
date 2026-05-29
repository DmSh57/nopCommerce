package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class ContactPage extends BasePage {

    public ContactPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public ContactPage open() {
        log.info("Opening ContactPage");
        return this;
    }

    @Override
    public ContactPage isPageOpened() {
        log.info("Waiting ContactPage opening");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h2")));
        return this;
    }

    public String getContactName() {
        log.info("Getting contact name");
        return driver.findElement(By.tagName("h2")).getText();
    }
}
