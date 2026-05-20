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
        loginPage.open()
                .login("will", "will")
                .openNewContactPage()
                .fillForm(contact)
                .clickSave()
                .isPageOpened();
        Assert.assertTrue(
                contactPage.getContactName().contains(contact.getFirstName()));
    }
}
