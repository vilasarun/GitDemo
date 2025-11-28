package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/features/secondProgram.feature", glue="stepDefinitions", dryRun = true,
monochrome=true, tags="@SmokeTest or @RegressionTest",plugin= {"pretty","html:target/cucumber.html", "json:target/cucumber.json"})
public class TestNGRunner extends AbstractTestNGCucumberTests{
//we write here code - go to feature file and run that code
	
}
