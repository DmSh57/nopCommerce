package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class AccountPage extends BasePage {

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Override
    public AccountPage open() {
        log.info("Opening AccountPage");
        return this;
    }

    @Override
    public AccountPage isPageOpened() {
        log.info("Waiting AccountPage opening");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[@class='module-title-text']")));
        return this;
    }

    public String getAccountName() {
        log.info("Getting account name");
        return driver.findElement(
                By.xpath("//h2[@class='module-title-text']")).getText();
    }
}
