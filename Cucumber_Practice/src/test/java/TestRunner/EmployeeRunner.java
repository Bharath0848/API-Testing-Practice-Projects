package TestRunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "./src/test/java/Feature/Employee_Controller.feature",
    glue = "StepDefinition",
    plugin = {"pretty","html:target/report.html"},
    monochrome = true
)
public class EmployeeRunner extends AbstractTestNGCucumberTests{

}
