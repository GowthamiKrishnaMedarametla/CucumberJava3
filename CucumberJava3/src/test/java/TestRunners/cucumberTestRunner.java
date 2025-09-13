package TestRunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(tags="",features= {"src\\test\\resources\\BackgroundFeatures"}, 
glue= {"StepDefinitions"},
plugin= {"pretty","html:target/htmlreport.html"}, publish=true)
public class cucumberTestRunner extends AbstractTestNGCucumberTests {

}
    