package pages;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

@Log4j2
public class LoginPage extends BasePage {

    @FindBy(id = "user_name")
    WebElement loginInput;

    @FindBy(id = "username_password")
    WebElement passwordInput;

    @FindBy(name = "Login")
    WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    @Override
    public LoginPage open() {
        log.info("LoginPage opening");
        driver.get("https://demo.suiteondemand.com/index.php?action=Login&module=Users");
        return isPageOpened();
    }

    @Override
    public LoginPage isPageOpened() {
        log.info("Waiting opening LoginPage");
        wait.until(ExpectedConditions.visibilityOf(loginButton));
        return this;
    }

    public MainPage login(String login, String password) {
        log.info("Add with positive cred: '{}' and '{}'", login, password);
        loginInput.sendKeys(login);
        passwordInput.sendKeys(password);
        loginButton.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("toolbar")));
        return new MainPage(driver);
    }
}