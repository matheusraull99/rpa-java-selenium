package com.rpa.bots;

import com.rpa.core.BrowserFactory;
import com.rpa.core.Observability;
import com.rpa.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

public class ExemploLogin {
    private static final Logger log = LoggerFactory.getLogger(ExemploLogin.class);

    public static void main(String[] args) {
        boolean headless = Boolean.parseBoolean(System.getenv().getOrDefault("HEADLESS", "false"));
        WebDriver driver = BrowserFactory.create(headless);
        try {
            Observability.runObserved("exemplo_login", driver, () -> {
                LoginPage login = new LoginPage(driver);
                login.open();
                login.login(
                    System.getenv().getOrDefault("DEMO_USER", "standard_user"),
                    System.getenv().getOrDefault("DEMO_PASS", "secret_sauce")
                );
                List<String> titles = driver.findElements(By.className("inventory_item_name"))
                    .stream().map(e -> e.getText()).collect(Collectors.toList());
                log.info("produtos_listados {}", titles);
                return titles;
            });
        } finally {
            driver.quit();
        }
    }
}
