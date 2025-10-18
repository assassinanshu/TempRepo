package ex1;

import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BaseTestJUNIT {
    WebDriver driver;

    @Before
    public void launchApp() throws InterruptedException {
        System.out.println("===============launchApp=================");
        // Launch Edge browser and application
        driver = new EdgeDriver();
        driver.get("https://demo.automationtesting.in/Alerts.html");
        driver.manage().window().maximize();

        Thread.sleep(3000);
    }

    @After
    public void closeApp() throws Exception {
        System.out.println("===============closeApp=================");
        Thread.sleep(7000);
        driver.close();
        driver.quit();
    }
}
