package ex1;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class AmazonSearch {

    @Test
    public void verifySeeAllOffersNavigation() throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        try {
            driver.manage().window().maximize();
            driver.get("https://www.amazon.in/");
            Thread.sleep(3000);

            driver.findElement(By.xpath("(//span[@class='a-truncate-cut'])[2]")).click();
            Thread.sleep(4000);

            String expectedTitle = "Amazon.in: Electronics Unmissable deals: Electronics";
            String actualTitle = driver.getTitle();

            System.out.println("Actual Title: " + actualTitle);

            Assert.assertEquals("Page title does not match!", expectedTitle, actualTitle);
            System.out.println("Page verification done successfully!");

        } finally {
            Thread.sleep(2000);
            driver.quit();
            System.out.println("Browser closed successfully.");
        }
    }
}
