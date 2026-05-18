package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Select {

    WebDriver driver;
    String name;

    public Select(WebDriver driver, String name) {
        this.driver = driver;
        this.name = name;
    }

    public void select(String text) {
        org.openqa.selenium.support.ui.Select select =
                new org.openqa.selenium.support.ui.Select(
                        driver.findElement(By.name(name)));
        select.selectByVisibleText(text);
    }
}
