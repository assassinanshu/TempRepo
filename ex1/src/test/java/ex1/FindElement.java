package ex1;


import java.util.List;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FindElement {

    @Test
    public void amazonLinkCount() throws Exception {

        // launch browser
        WebDriver driver = new EdgeDriver();
        System.out.println("Browser launched");

        // open Amazon
        driver.get("https://www.amazon.in");
        System.out.println("Amazon opened");

        // find all links on the page
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // print total count
        System.out.println("Total links found: " + links.size());

        // wait 2 seconds
        Thread.sleep(2000);

        // close the browser
        driver.quit();
        System.out.println("Browser closed");
    }
}
