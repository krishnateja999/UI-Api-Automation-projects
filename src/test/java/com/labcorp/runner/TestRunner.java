package com.labcorp.runner;

import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;


@CucumberOptions(features={"src/test/resources/features/validate_CareersPage.feature"},
					glue= {"com.labcorp.stepdefinitions"},
					monochrome = true,
					plugin = {"pretty","html:target/HTMLReport/careerPage.html"})
public class TestRunner extends AbstractTestNGCucumberTests{

}
