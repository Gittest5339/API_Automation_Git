package cucumber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
	@CucumberOptions(features ="C:/Users/PravalikaPalem/Eclipse/Cucumber_Practice/src/test/java/features",plugin = "json:target/cucumber-report.json",glue= {"StepDefinitions"},
						tags ="@DeletePlace")
	public class TestRunnerTest{
		
}