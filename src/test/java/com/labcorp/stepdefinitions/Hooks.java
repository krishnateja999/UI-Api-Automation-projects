package com.labcorp.stepdefinitions;
import com.labcorp.Base.Drivers;
import io.cucumber.java.After;
import io.cucumber.java.Before;


public class Hooks {
	
	
	@Before
	public void setUp() {
		Drivers.BrowserSetup();
	}
	
	
	@After
	public  void tearDown() {
		Drivers.BrowserQuit();
	}

}
