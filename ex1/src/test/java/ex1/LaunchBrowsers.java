package ex1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LaunchBrowsers {
    public static void main(String[] args) throws InterruptedException {
        String browser = "chrome";

        WebDriver driver;

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
            System.out.println("Launching Chrome...");
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
            System.out.println("Launching Edge...");
        } else {
            System.out.println("Invalid browser name!");
            return; // exit program
        }

        Thread.sleep(2000); // wait 2 seconds
        driver.quit();
        System.out.println("Browser closed.");
    }
}
