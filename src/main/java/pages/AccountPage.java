package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends BasePage {

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public String getAccountName() {
        return driver.findElement(
                By.xpath("//h2[@class='module-title-text']")).getText();
    }
}
