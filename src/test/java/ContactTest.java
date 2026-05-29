import dto.Contact;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactTest extends BaseTest {

    @Test
    public void createContactTest() throws InterruptedException {
        Contact contact = Contact.builder()
                .firstName("Dmitry")
                .lastName("Shapovalov")
                .jobTitle("QA")
                .mobile("+123456")
                .department("IT")
                .fax("+987654")
                .email("test@test.com")
                .officePhone("+37529")
                .build();
       loginStep.auth("will", "will");
       contactStep.createAddContactPage(contact);
        Assert.assertTrue(
                contactPage.getContactName().contains(contact.getFirstName()));
    }
}
