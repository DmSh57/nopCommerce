import dto.Account;
import dto.AccountFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountTest extends BaseTest {

    @Test
    public void createAccountTest() {
        Account account = Account.builder()
                .name("Test Company")
                .phone("123456")
                .fax("987654")
                .website("onliner.ru")
                .street("Test Street")
                .type("Investor")
                .industry("Banking")
                .build();

        Account account1 = AccountFactory.getAccount("Investor", "Banking");

       loginStep.auth("will", "will");
       accountStep.createAddAccount(account);
        Assert.assertTrue(accountPage.getAccountName().equalsIgnoreCase(account.getName()));
    }
}


