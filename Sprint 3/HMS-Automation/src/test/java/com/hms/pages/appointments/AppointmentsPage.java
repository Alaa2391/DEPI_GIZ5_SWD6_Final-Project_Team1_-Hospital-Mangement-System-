package com.hms.pages.appointments;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for the Appointments tab (Admin console).
 * Rule from the team guide: locators + UI actions live HERE, assertions live in the Test class.
 *
 * NOTE: the locators below are written from the test-case sheet (labels/buttons names).
 * Confirm them once with DevTools (F12) before the first run.
 */
public class AppointmentsPage extends BasePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ---------- Book Appointment form ----------
    private static final String BOOK_FORM =
            "//form[.//button[contains(normalize-space(.),'Book')]]";

    private final By patientSelect  = By.xpath("(" + BOOK_FORM + "//select)[1]");
    private final By doctorSelect   = By.xpath("(" + BOOK_FORM + "//select)[2]");
    private final By dateTimeInput  = By.xpath(BOOK_FORM + "//input[@type='datetime-local']");
    private final By reasonInput    = By.xpath("(" + BOOK_FORM
            + "//input[not(@type='datetime-local')] | " + BOOK_FORM + "//textarea)[1]");
    private final By bookButton     = By.xpath(BOOK_FORM + "//button[contains(normalize-space(.),'Book')]");

    // ---------- Appointments by Patient ----------
    private final By loadButton     = By.xpath("//button[contains(normalize-space(.),'Load Appointments')]");
    // the <select> that sits right before the "Load Appointments" button
    private final By loadPatientSelect =
            By.xpath("(//button[contains(normalize-space(.),'Load Appointments')]/preceding::select)[last()]");

    public AppointmentsPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // same value as explicit.wait in config.properties
    }

    // ================= UI actions =================

    public void fillBookingForm(int patientIndex, int doctorIndex, String dateTimeLocal, String reason) {
        selectByIndex(patientSelect, patientIndex);
        selectByIndex(doctorSelect, doctorIndex);
        setDateTime(dateTimeLocal);
        WebElement reasonEl = wait.until(ExpectedConditions.visibilityOfElementLocated(reasonInput));
        reasonEl.clear();
        reasonEl.sendKeys(reason);
    }

    public void clickBook() {
        wait.until(ExpectedConditions.elementToBeClickable(bookButton)).click();
    }

    public void bookAppointment(int patientIndex, int doctorIndex, String dateTimeLocal, String reason) {
        fillBookingForm(patientIndex, doctorIndex, dateTimeLocal, reason);
        clickBook();
    }

    public void loadAppointments(int patientIndex) {
        selectByIndex(loadPatientSelect, patientIndex);
        wait.until(ExpectedConditions.elementToBeClickable(loadButton)).click();
    }

    // ================= Read helpers (no assertions here) =================

    /** true if a table cell containing the reason shows up within the given seconds. */
    public boolean isReasonListed(String reason, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//table//td[contains(normalize-space(.),'" + reason + "')]")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** true if any text on the page contains the given (lower-case) text within the given seconds. */
    public boolean isMessageDisplayed(String lowerCaseText, int seconds) {
        By message = By.xpath("//*[contains(translate(normalize-space(text()),"
                + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + lowerCaseText + "')]");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(message));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ================= Private helpers =================

    private void selectByIndex(By locator, int index) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        // wait until the dropdown is filled (placeholder + real options)
        wait.until(d -> new Select(d.findElement(locator)).getOptions().size() > index);
        new Select(driver.findElement(locator)).selectByIndex(index);
    }

    /** datetime-local inputs are unreliable with sendKeys, so set the value the way React expects. */
    private void setDateTime(String dateTimeLocal) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(dateTimeInput));
        ((JavascriptExecutor) driver).executeScript(
                "const el = arguments[0];"
              + "const setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;"
              + "setter.call(el, arguments[1]);"
              + "el.dispatchEvent(new Event('input',  {bubbles: true}));"
              + "el.dispatchEvent(new Event('change', {bubbles: true}));",
                el, dateTimeLocal);
    }
}
