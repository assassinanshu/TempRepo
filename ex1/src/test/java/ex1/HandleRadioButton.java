package ex1;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HandleRadioButton extends BaseTestJUNIT {

    @Test
    public void clickFemaleRadioButton() throws InterruptedException {
        System.out.println("Running test: clickFemaleRadioButton");

        WebElement femaleRadio = driver.findElement(By.xpath("//input[@value='male']"));

        if (femaleRadio.isEnabled()) {
            femaleRadio.click();
            System.out.println(" Male radio button clicked successfully.");
        } else {
            System.out.println(" Male radio button is disabled.");
        }

        Thread.sleep(2000);
    }
}
