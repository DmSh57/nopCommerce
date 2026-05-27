package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class Textarea {

    WebDriver driver;
    String name;

    public Textarea(WebDriver driver, String name) {
        this.driver = driver;
        this.name = name;
    }

    public void write(String text) {
        log.info("Writing '{}' in to '{}' ", text, name);
        driver.findElement(By.name(name)).sendKeys(text);
    }
}
