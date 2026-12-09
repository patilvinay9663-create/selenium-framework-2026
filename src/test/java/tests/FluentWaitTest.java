package tests;

import org.testng.annotations.Test;
import org.openqa.selenium.By;

import base.BaseTest;

public class FluentWaitTest extends BaseTest {

    @Test
    public void verifyFluentWait() {

        waitUtils.fluentWaitForElement(
            By.id("login-button")
        );

        System.out.println("Login button is visible");
    }
}