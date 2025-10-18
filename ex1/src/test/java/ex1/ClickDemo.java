package ex1;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Alert;

public class ClickDemo {

    @Test
    public void contextAndDoubleClick() throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        Thread.sleep(2000);

        Actions actions = new Actions(driver);

        
        WebElement rightClickBtn = driver.findElement(By.xpath("//span[text()='right click me']"));
        actions.contextClick(rightClickBtn).perform();
        Thread.sleep(1500); 

       
        WebElement editOption = driver.findElement(By.xpath("//span[text()='Edit']"));
        editOption.click();
        System.out.println(" Right-click performed and 'Edit' option clicked");

       
        Alert rightClickAlert = driver.switchTo().alert();
        System.out.println("Alert text (Right click): " + rightClickAlert.getText());
        rightClickAlert.accept();

        Thread.sleep(3000); 

        
        WebElement doubleClickBtn = driver.findElement(By.xpath("//button[text()='Double-Click Me To See Alert']"));
        actions.doubleClick(doubleClickBtn).perform();
        Thread.sleep(1500);

       
        Alert doubleClickAlert = driver.switchTo().alert();
        System.out.println("Alert text (Double click): " + doubleClickAlert.getText());
        doubleClickAlert.accept();

        System.out.println(" Double-click alert handled successfully");

        Thread.sleep(2000); 
        driver.quit(); 
    }
}
