package com.hms.pages.admissions;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Extra helpers needed by the Admissions module pages (React-controlled inputs, dropdown waits,
 * toast messages). It extends the shared BasePage, so the shared framework classes stay untouched.
 */
public abstract class AdmissionsPageBase extends BasePage {

    private final By toast = By.cssSelector(".toast");

    protected AdmissionsPageBase(WebDriver driver) {
        super(driver);
    }

    protected WebElement visible(By locator) {
        return waitForVisibility(locator);
    }

    /** Click with retry: the page shifts when the toast appears/disappears. */
    protected void safeClick(By locator) {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                click(locator);
                return;
            } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
                if (attempt == 2) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(locator));
                }
            }
        }
    }

    /**
     * Sets an input value the way React expects it (native setter + input event).
     * Needed for date / datetime-local fields and for clearing React-controlled inputs.
     */
    protected void setValueViaJs(By locator, String value) {
        WebElement element = visible(locator);
        ((JavascriptExecutor) driver).executeScript(
                "const el = arguments[0];"
                        + "const setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;"
                        + "setter.call(el, arguments[1]);"
                        + "el.dispatchEvent(new Event('input', { bubbles: true }));"
                        + "el.dispatchEvent(new Event('change', { bubbles: true }));",
                element, value);
    }

    /** Waits until the option exists (lists are filled asynchronously by the app), then selects it. */
    protected void selectByVisibleText(By selectLocator, String optionText) {
        wait.until(d -> {
            try {
                return new Select(d.findElement(selectLocator)).getOptions().stream()
                        .anyMatch(o -> o.getText().trim().equals(optionText));
            } catch (StaleElementReferenceException | NoSuchElementException e) {
                return false;
            }
        });
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                new Select(driver.findElement(selectLocator)).selectByVisibleText(optionText);
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) {
                    throw e;
                }
            }
        }
    }

    protected boolean isVisibleWithin(By locator, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected boolean isPresentNow(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    /** Builds a safe XPath string literal (handles apostrophes and quotes in test data). */
    protected static String xp(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        if (!value.contains("\"")) {
            return "\"" + value + "\"";
        }
        String[] parts = value.split("'", -1);
        StringBuilder sb = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                sb.append(", \"'\", ");
            }
            sb.append("'").append(parts[i]).append("'");
        }
        return sb.append(")").toString();
    }

    // ---------- toast message (auto-hides after ~4 s) ----------

    /** Waits for a toast containing the text and returns the full toast text. */
    public String waitForToast(String expectedText) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(toast, expectedText));
        return driver.findElement(toast).getText().trim();
    }

    public void waitForToastToDisappear() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(toast));
    }

    /** True if any toast shows up within the given number of seconds. */
    public boolean isToastShownWithin(int seconds) {
        return isVisibleWithin(toast, seconds);
    }
}
