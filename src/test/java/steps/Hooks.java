package steps;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import core.DriverFactory;
import core.ExtentManager;
import core.ScreenshotUtil;
import io.cucumber.java.*;
import utils.TestResultWriter;

public class Hooks {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> scenarioTest = new ThreadLocal<>();

    @BeforeAll
    public static void beforeAll() {
        extent = ExtentManager.getInstance();
        TestResultWriter.clear();
    }

    @Before
    public void setUp(Scenario scenario) {
        ExtentTest test = extent.createTest(scenario.getName());
        scenarioTest.set(test);
        DriverFactory.getDriver().manage().deleteAllCookies();
    }

    @After
    public void tearDown(Scenario scenario) {
        ExtentTest test = scenarioTest.get();
        if (scenario.isFailed()) {
            String screenshotPath = ScreenshotUtil.capture(DriverFactory.getDriver(), scenario.getName());
            test.log(Status.FAIL, "Scenario failed: " + scenario.getName())
                .addScreenCaptureFromPath(screenshotPath);
        } else {
            test.log(Status.PASS, "Scenario passed: " + scenario.getName());
        }
        DriverFactory.quitDriver();
    }

    @AfterAll
    public static void afterAll() {
        if (extent != null) {
            extent.flush();
        }
        TestResultWriter.save("target/test-results/results.json");
    }
}
