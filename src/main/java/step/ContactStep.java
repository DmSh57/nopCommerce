package step;

import dto.Contact;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.AddContactPage;

@Log4j2
public class ContactStep {
    WebDriver driver;
    AddContactPage addContactPage;


    public ContactStep(WebDriver driver) {
        this.driver = driver;
        addContactPage = new AddContactPage(driver);
    }

    public void createAddContactPage(Contact contact){
        log.info("Create add contact: '{}'", contact);
        addContactPage.open()
                .isPageOpened()
                .fillForm(contact)
                .clickSave();
    }
}
