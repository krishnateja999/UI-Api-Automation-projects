package com.Labcorp_RestAssuredApi.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(features = {"src/test/resources/features/GetRequest.feature"},
					glue = {"com.Labcorp_RestAssuredApi.stepdefinations"},
					monochrome = true,
					plugin = {"pretty","html:target/HTMLReport/cucumber-report.html"})
public class runner extends AbstractTestNGCucumberTests{

}
