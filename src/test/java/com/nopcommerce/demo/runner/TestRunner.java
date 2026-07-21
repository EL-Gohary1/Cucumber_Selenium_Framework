package com.nopcommerce.demo.runner;

import com.nopcommerce.demo.base.BaseTest;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/resources/features",
        glue = {"com.nopcommerce.demo.stepdefinitions", "com.nopcommerce.demo.hook"},
        plugin = {"pretty", "html:target/cucumber-reports/cucumber-html-report.html", "json:target/cucumber-reports/Cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"})
public class TestRunner extends BaseTest {

}
