package com.souf.javaya.UserSteps;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

// This tells JUnit Platform to run tests using the Cucumber engine
@Suite
@IncludeEngines("cucumber")
// This tells Cucumber where to find the feature files
@SelectClasspathResource("features/user.feature") 
// This tells Cucumber where to find the step definitions (the UserSteps class)
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.souf.javaya.UserSteps")
public class CucumberTest {
  
}