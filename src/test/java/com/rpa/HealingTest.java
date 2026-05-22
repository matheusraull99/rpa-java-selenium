package com.rpa;

import com.rpa.core.BrowserFactory;
import com.rpa.core.Healing;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.assertj.core.api.Assertions.assertThat;

public class HealingTest {

    @Test
    void locateAny_falls_back_to_second() {
        WebDriver driver = BrowserFactory.create(true);
        try {
            driver.get("data:text/html,<button id='btn2'>OK</button>");
            WebElement el = Healing.locateAny(driver, By.id("btn_inexistente"), By.id("btn2"));
            assertThat(el.getText()).isEqualTo("OK");
        } finally {
            driver.quit();
        }
    }
}
