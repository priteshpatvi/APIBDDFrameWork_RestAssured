package cucumber.Options;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
//here tag is expecting String only not in curly braces so if we want more api then we can use or and like this
@CucumberOptions(features="src/test/java/feature",glue= {"stepDefination"}, tags= "@AddPlace")
public class TestRunner {

	
	
}
