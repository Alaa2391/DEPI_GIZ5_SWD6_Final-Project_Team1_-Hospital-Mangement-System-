package com.hms.pages.patients;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PatientsPage extends BasePage {

    // ===== Locators =====
    private final By nameField   = By.cssSelector("input[placeholder='John Doe']");
    private final By emailField  = By.cssSelector("input[placeholder='john@example.com']");
    private final By phoneField  = By.cssSelector("input[placeholder='+91 98765 43210']");
    private final By dobField    = By.cssSelector("input[type='date']");
    private final By createButton = By.cssSelector("form button");

    // All patients table rows
    private final By tableRows = By.cssSelector("tbody tr");

    public PatientsPage(WebDriver driver) {
        super(driver);
    }

    // ===== Actions  =====
    public void enterName(String name) {
        type(nameField, name);
    }

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPhone(String phone) {
        type(phoneField, phone);
    }

    //  MM-dd-yyyy
    public void enterDob(String dob) {
        type(dobField, dob);
    }

    public void clickCreate() {
        click(createButton);
    }

    // ===== Checks =====
    public int getRowCount() {
        return driver.findElements(tableRows).size();
    }

    public boolean isPatientInTable(String name, String email, String phone) {
        By row = By.xpath("//tr[td[text()='" + name + "'] and td[text()='" + email + "'] and td[text()='" + phone + "']]");
        return isDisplayed(row);   // بيستنى الصف يظهر
    }
}