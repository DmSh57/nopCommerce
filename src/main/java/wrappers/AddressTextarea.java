package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class AddressTextarea {

    WebDriver driver;
    String addressLabel;
    String fieldLabel;

    public AddressTextarea(WebDriver driver,
                           String addressLabel,
                           String fieldLabel) {
        this.driver = driver;
        this.addressLabel = addressLabel;
        this.fieldLabel = fieldLabel;
    }

    public void write(String text) {
        log.info("Writing '{}' in to '{}' in '{}' ", text, addressLabel, fieldLabel);
        driver.findElement(By.xpath(
                "//*[contains(text(),'" + addressLabel + "')]" +
                        "/ancestor::div[contains(@class,'edit-view-row-item')]" +
                        "//*[contains(text(),'" + fieldLabel + "')]" +
                        "/ancestor::tr//textarea")).sendKeys(text);
    }
}
