package test2;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
    features = "src/test/resources/feature2", 
    	glue = {"stepdefinition"}, 
    		plugin = {"pretty", "html:target/cucumber-reports/cucumber.html"} 
)
public class testrunner2 extends AbstractTestNGCucumberTests {
   
}

