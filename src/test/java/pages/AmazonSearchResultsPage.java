package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AmazonSearchResultsPage {
    private WebDriver driver;

    public AmazonSearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductName() {
        try {
            // Updated locator for product title
            return driver.findElement(
                    By.cssSelector("span.a-size-medium.a-color-base.a-text-normal")
            ).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getPrice() {
        try {
            // Updated locator for price
            return driver.findElement(
                    By.cssSelector("span.a-price-whole")
            ).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getRating() {
        try {
            // Rating locator still valid
            return driver.findElement(
                    By.cssSelector("span.a-icon-alt")
            ).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getReviews() {
        try {
            // Updated locator for reviews count
            return driver.findElement(
                    By.cssSelector("span.a-size-base.s-underline-text")
            ).getText();
        } catch (Exception e) {
            return "";
        }
    }
}