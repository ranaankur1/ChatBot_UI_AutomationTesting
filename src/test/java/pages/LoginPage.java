package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    private final By loginWithCredBtn = By.xpath("//button[contains(text(),'Login using Credentials')]");
    private final By emailInput = By.id("email");
    private final By passwordInput = By.id("password");
    private final By signInBtn = By.xpath("//button[contains(text(),'Sign in')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // wait max 15s
    }

    public void login(String email, String password){
        // Wait until login button is visible and clickable
        WebElement btn =wait.until(ExpectedConditions.elementToBeClickable(loginWithCredBtn));
        btn.click();

   
        WebElement emailEl = driver.findElement(emailInput);
        emailEl.clear();
        emailEl.sendKeys(email);
        WebElement passEl = driver.findElement(passwordInput);
        passEl.clear();
        passEl.sendKeys(password);
        driver.findElement(signInBtn).click();
    }
}