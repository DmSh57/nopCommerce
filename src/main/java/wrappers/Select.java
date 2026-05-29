package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class Select {

    WebDriver driver;
    String name;

    public Select(WebDriver driver, String name) {
        this.driver = driver;
        this.name = name;
    }

    public void select(String text) {
        log.info("Select '{}' inside select '{}'", text, name);
        org.openqa.selenium.support.ui.Select select =
                new org.openqa.selenium.support.ui.Select(
                        driver.findElement(By.name(name)));
        select.selectByVisibleText(text);
    }
}
