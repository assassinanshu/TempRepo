package ex1;

import org.junit.Test;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

@SuppressWarnings("unused")
public class OrangeHRMAddUser extends BaseTestJUNIT {

    @Test
    public void addNewUser() throws InterruptedException {
        // 🔹 Login Page
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);

        // 🔹 Click Admin in sidebar
        driver.findElement(By.xpath("//a[@href='/web/index.php/admin/viewAdminModule']")).click();
        Thread.sleep(3000);

        // 🔹 Click Add (+) button
        driver.findElement(By.cssSelector(".oxd-icon.bi-plus.oxd-button-icon")).click();
        Thread.sleep(3000);

        // 🔹 Select User Role (ESS)
        driver.findElement(By.xpath("//label[text()='User Role']/../following-sibling::div//div[contains(@class,'oxd-select-text')]")).click();
        driver.findElement(By.xpath("//span[text()='ESS']")).click();
        Thread.sleep(2000);

        // 🔹 Employee Name
        WebElement empName = driver.findElement(By.xpath("//input[@placeholder='Type for hints...']"));
        empName.sendKeys("Fiona");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[contains(text(),'Fiona Grace')]")).click();
        Thread.sleep(2000);

        // 🔹 Status (Enabled)
        driver.findElement(By.xpath("//label[text()='Status']/../following-sibling::div//div[contains(@class,'oxd-select-text')]")).click();
        driver.findElement(By.xpath("//span[text()='Enabled']")).click();
        Thread.sleep(2000);

        // 🔹 Username
        driver.findElement(By.xpath("//label[text()='Username']/../following-sibling::div/input"))
              .sendKeys("TestUser12345");
        Thread.sleep(1000);

        // 🔹 Password
        driver.findElement(By.xpath("//label[text()='Password']/../following-sibling::div/input"))
              .sendKeys("Password@123");

        // 🔹 Confirm Password
        driver.findElement(By.xpath("//label[text()='Confirm Password']/../following-sibling::div/input"))
              .sendKeys("Password@123");

        // 🔹 Save
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(5000);

        // 🔹 Validation
        WebElement successToast = driver.findElement(By.xpath("//p[contains(@class,'oxd-text--toast-message')]"));
        Assert.assertTrue("User not added successfully!", successToast.isDisplayed());

        System.out.println("✅ User added successfully in OrangeHRM!");
    }
}
