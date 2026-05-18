package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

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
        driver.findElement(By.xpath(
                "//*[contains(text(),'" + addressLabel + "')]" +
                        "/ancestor::div[contains(@class,'edit-view-row-item')]" +
                        "//*[contains(text(),'" + fieldLabel + "')]" +
                        "/ancestor::tr//textarea")).sendKeys(text);
    }
}
