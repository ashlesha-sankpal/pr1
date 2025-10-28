package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src\\test\\resources\\FeatureFile", // Folder path of feature file
    glue = {"stepsDef", "hooks"}, // With Step Definition and Hooks-> folder name of step defination andHOOKS classes
    plugin = {"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
    monochrome = true
)
// Without TestNG (comment in image)public class TestRunner


public class TestRunner extends AbstractTestNGCucumberTests {
}
