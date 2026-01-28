package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Main {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://practicetestautomation.com/practice-test-login/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // wait until the button is present and clickable
        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']"))
        );
        submitButton.click();
        System.out.println(submitButton);
        WebElement submitButtonCssSelector = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button[id='submit']"))
        );
        submitButton.click();
        // click the button
        System.out.println(submitButtonCssSelector);
        driver.quit();
    }

}