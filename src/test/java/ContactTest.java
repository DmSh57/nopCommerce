import dto.Contact;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTest extends BaseTest {

    @Test
    public void createContactTest() throws InterruptedException {
        Contact contact = new Contact(
                "Dmitry",
                "Shapovalov",
                "QA",
                "+123456",
                "IT",
                "+987654",
                "test@test.com",
                "+37529",
                "Test description");
        loginPage.open();
        loginPage.login("will", "will");
        mainPage.openNewContactPage();
        addContactPage.fillForm(contact);
        addContactPage.clickSave();
        Thread.sleep(2000);
        Assert.assertTrue(
                driver.getPageSource().contains(contact.getFirstName()),
                "Контакт не создан"
        );
    }
}
