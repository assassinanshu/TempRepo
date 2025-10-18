package ex1;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class SubmitButton {

    @Test
    public void clickSubmit() throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.get("https://demoqa.com/automation-practice-form");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);");
        Thread.sleep(1000);

        driver.findElement(By.cssSelector(".btn.btn-primary")).click();

        System.out.println(" Submit button clicked successfully!");

        Thread.sleep(2000);
        driver.quit();
    }
}
