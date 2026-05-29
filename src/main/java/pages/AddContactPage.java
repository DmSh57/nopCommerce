package pages;

import dto.Contact;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.Input;
import wrappers.Textarea;

@Log4j2
public class AddContactPage extends BasePage {

    Input firstNameInput;
    Input lastNameInput;
    Input titleInput;
    Input mobileInput;
    Input departmentInput;
    Input faxInput;
    Input officePhoneInput;
    Textarea descriptionTextarea;

    public AddContactPage(WebDriver driver) {
        super(driver);

        firstNameInput = new Input(driver, "first_name");
        lastNameInput = new Input(driver, "last_name");
        titleInput = new Input(driver, "title");
        mobileInput = new Input(driver, "phone_mobile");
        departmentInput = new Input(driver, "department");
        faxInput = new Input(driver, "phone_fax");
        officePhoneInput = new Input(driver, "phone_work");
        descriptionTextarea = new Textarea(driver, "description");
    }

    @Override
    public AddContactPage open() {
        log.info("Opening ContactPage");
        driver.get("https://demo.suiteondemand.com/index.php?module=Contacts&action=EditView");
        return isPageOpened();
    }

    @Override
    public AddContactPage isPageOpened() {
        log.info("Waiting opening ContactPage");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("SAVE")));
        return this;
    }

    public AddContactPage fillForm(Contact contact) {
        log.info("Add new contact with name: '{}'", contact);
        firstNameInput.write(contact.getFirstName());
        lastNameInput.write(contact.getLastName());
        titleInput.write(contact.getJobTitle());
        mobileInput.write(contact.getMobile());
        departmentInput.write(contact.getDepartment());
        faxInput.write(contact.getFax());
        driver.findElement(By.id("Contacts0emailAddress0")).sendKeys(contact.getEmail());
        officePhoneInput.write(contact.getOfficePhone());
        return this;
    }

    public ContactPage clickSave() {
        log.info("Click button 'save'");
        WebElement saveButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("SAVE")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveButton);
        return new ContactPage(driver);
    }
}