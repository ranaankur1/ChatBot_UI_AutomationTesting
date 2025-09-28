package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ChatPage {
    private final WebDriver driver;

    private final By chatInput = By.xpath("//*[@id='chat-input']/p");
    private final By botMessages = By.id("messages-container");

    public ChatPage(WebDriver driver) {
        this.driver = driver;
    }

    public void sendMessage(String message) throws InterruptedException {
        	new WebDriverWait(driver, Duration.ofSeconds(10))
				.until(ExpectedConditions.elementToBeClickable(chatInput));
    	driver.findElement(chatInput).sendKeys(message + "\n");
        Thread.sleep(20000);
    }

    public String getLastBotMessage() {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(botMessages))
                .getText();
    }
}