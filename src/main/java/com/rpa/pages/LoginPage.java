package com.rpa.pages;

import com.rpa.core.Healing;
import com.rpa.core.WaitHelpers;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    public static final String URL = "https://www.saucedemo.com/";
    private final WebDriver driver;

    public LoginPage(WebDriver driver) { this.driver = driver; }

    public void open() { driver.get(URL); }

    public void login(String user, String password) {
        Healing.locateAny(driver, By.id("user-name"), By.cssSelector("[data-test='username']")).sendKeys(user);
        Healing.locateAny(driver, By.id("password"), By.cssSelector("[data-test='password']")).sendKeys(password);
        Healing.locateAny(driver, By.id("login-button"), By.cssSelector("[data-test='login-button']")).click();
        WaitHelpers.untilUrlContains(driver, "/inventory.html", 10);
    }
}
