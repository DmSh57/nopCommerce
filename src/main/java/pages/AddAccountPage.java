package pages;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.AddressTextarea;
import wrappers.Input;
import wrappers.Select;

@Log4j2
public class AddAccountPage extends BasePage {

    Input nameInput;
    Input phoneInput;
    Input faxInput;
    Input websiteInput;
    AddressTextarea streetTextarea;
    Select typeSelect;
    Select industrySelect;

    public AddAccountPage(WebDriver driver) {
        super(driver);

        nameInput = new Input(driver, "name");
        phoneInput = new Input(driver, "phone_office");
        faxInput = new Input(driver, "phone_fax");
        websiteInput = new Input(driver, "website");
        streetTextarea = new AddressTextarea(
                driver,
                "Billing Address",
                "Street");
        typeSelect = new Select(driver, "account_type");
        industrySelect = new Select(driver, "industry");
    }

    @Override
    public AddAccountPage open() {
        log.info("Opening AccountPage");
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView");
        return isPageOpened();
    }

    @Override
    public AddAccountPage isPageOpened() {
        log.info("Waiting opening AccountPage");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("SAVE")));
        return this;
    }

    public AddAccountPage fillForm(Account account) {
        log.info("Add new account with name: '{}'", account);
        nameInput.write(account.getName());
        phoneInput.write(account.getPhone());
        faxInput.write(account.getFax());
        websiteInput.write(account.getWebsite());
        streetTextarea.write(account.getStreet());
        typeSelect.select(account.getType());
        industrySelect.select(account.getIndustry());
        return this;
    }

    public AccountPage clickSave() {
        log.info("Click button 'save'");
        WebElement saveButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("SAVE")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveButton);
        return new AccountPage(driver);
    }
}
