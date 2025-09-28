package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps"},
        plugin = {
        		"pretty",
        	    "html:target/cucumber-report/cucumber.html",
        	    "json:target/cucumber-report/cucumber.json",
        	    "junit:target/cucumber-report/cucumber.xml"
        },
        
        monochrome = true
        // tags = "@chat or @security"   // Currently comment it as i am running all tags
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
