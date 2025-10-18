import time
from pages.register_page import RegisterPage

def test_click_helen_checkbox(setup):
    driver = setup
    page = RegisterPage(driver)

    page.open_page()
    time.sleep(2)
    page.click_helen_checkbox()
    time.sleep(2)

    print(" Test passed: Helen Bennett checkbox clicked successfully!")
