package org.maven.project;

import org.testng.annotations.DataProvider;

public class Sample {
	
	    @DataProvider(name = "LoginData")
	    public Object[][] loginData() {

	        return new Object[][] {

	            {"user@phptravels.com", "demouser"},   
	            {"wronguser@gmail.com", "demouser"},   
	            {"user@phptravels.com", "wrongpass"},  
	            {"", ""}                               

	        };
	    }
	}

	

