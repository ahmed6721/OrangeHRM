package com.Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "./src/main/resources/OrangeHRM_Login.feature", // Path to your feature files
glue = "StepDefination", // Path to your step definition package
plugin = { "json:target/cucumbr.json" }, // Reporting plugins
monochrome = true // Readable console output
)
public class Runner extends AbstractTestNGCucumberTests {
	


}