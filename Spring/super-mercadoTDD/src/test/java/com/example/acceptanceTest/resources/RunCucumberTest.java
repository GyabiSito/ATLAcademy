package com.example.acceptanceTest.resources;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/java/com/example/acceptanceTest/resources/features"},
        glue = {"com.example.acceptanceTest.resources"},
        plugin = {"pretty","html:target/cucumber-report.html"},
        tags="@jose",
        stepNotifications = true
)
public class RunCucumberTest {
}
