package com.Labcorp_RestAssuredApi.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(features = {"src/test/resources/features/postRequest.feature"},
					glue= {"com.Labcorp_RestAssuredApi.stepdefinations"},
					monochrome = true,
					plugin = {"pretty","html:target/HTMLReport/cucumber-post-reports.html"})
public class postRunner extends AbstractTestNGCucumberTests{

}
