package step;

import dto.Account;
import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.WebDriver;
import pages.AddAccountPage;

@Log4j2
public class AccountStep {

    WebDriver driver;
    AddAccountPage addAccountPage;

    public AccountStep(WebDriver driver) {
        this.driver = driver;
        addAccountPage = new AddAccountPage(driver);
    }

    public void createAddAccount(Account account){
        log.info("Create add account: '{}'", account);
        addAccountPage.open()
                .isPageOpened()
                .fillForm(account)
                .clickSave();
    }
}
