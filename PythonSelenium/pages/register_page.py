from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
import time

class RegisterPage:
    # ✅ Locator using descendant axis for Helen Bennett's checkbox
    helen_checkbox_xpath = "//table[@id='contactList']/descendant::td[text()='Helen Bennett']/preceding-sibling::td/input[@type='checkbox']"

    def __init__(self, driver):
        self.driver = driver

    def open_page(self):
        self.driver.get("https://www.hyrtutorials.com/p/add-padding-to-containers.html")

    def click_helen_checkbox(self):
        wait = WebDriverWait(self.driver, 15)

        # ✅ Wait for table and checkbox to load
        checkbox = wait.until(EC.presence_of_element_located((By.XPATH, self.helen_checkbox_xpath)))

        # ✅ Scroll to checkbox (ensure it’s visible)
        self.driver.execute_script("arguments[0].scrollIntoView({block: 'center'});", checkbox)
        time.sleep(1)

        # ✅ Click the checkbox
        checkbox.click()
        print(" Checkbox for Helen Bennett clicked successfully!")
