import dto.Account;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountTest extends BaseTest {

    @Test
    public void createAccountTest() {
        Account account = new Account(
                "Test Company",
                "123456",
                "987654",
                "onliner.ru",
                "Test Street",
                "Investor",
                "Banking");
        loginPage.open()
                .login("will", "will")
                .openNewAccountPage()
                .fillForm(account)
                .clickSave();
        Assert.assertTrue(accountPage.getAccountName().equalsIgnoreCase(account.getName()));
    }
}


