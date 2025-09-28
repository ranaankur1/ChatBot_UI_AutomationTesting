package steps;

import java.util.List;

import org.openqa.selenium.WebDriver;

import core.Config;
import core.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ChatPage;
import pages.LoginPage;
import utils.TestCaseData;
import utils.TestDataLoader;
import utils.ValidationUtils;

public class StepDefs {

    private WebDriver driver;
    private LoginPage loginPage;
    private ChatPage chatPage;

    @Given("I open the application")
    public void iOpenTheApplication() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        chatPage = new ChatPage(driver);

        String url = Config.getProperty("baseUrl");
        if (url == null || url.isEmpty()) {
            throw new RuntimeException("Base URL is missing in config.properties");
        }
        driver.get(url);
    }

    @When("I login with email {string} and password {string}")
    public void iLoginWithEmailAndPassword(String email, String password) throws InterruptedException {
        loginPage.login(email, password);
    }

    @And("I send a message {string}")
    public void iSendAMessage(String message) throws InterruptedException {
        chatPage.sendMessage(message);
    }

    @Then("I should see a bot response matching expected data {string}")
    public void iShouldSeeABotResponseMatchingExpectedData(String testId) {
        List<TestCaseData> cases = TestDataLoader.load("src/test/resources/test-data.json");
        TestCaseData test = cases.stream()
                .filter(tc -> tc.id.equals(testId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Test ID not found: " + testId));

        String actual = chatPage.getLastBotMessage();
        ValidationUtils.validateResponse(actual, test);
    }
}
