package com.rpa.core;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public final class Healing {
    private static final Logger log = LoggerFactory.getLogger(Healing.class);
    private Healing() {}

    public static WebElement locateAny(WebDriver driver, By... selectors) {
        Exception last = null;
        for (int i = 0; i < selectors.length; i++) {
            By sel = selectors[i];
            try {
                WebElement el = new WebDriverWait(driver, Duration.ofMillis(1500))
                    .until(ExpectedConditions.visibilityOfElementLocated(sel));
                if (i > 0) log.warn("healing_used primary={} chosen={} pos={}", selectors[0], sel, i);
                return el;
            } catch (Exception e) { last = e; }
        }
        throw new NoSuchElementException("Nenhum seletor encontrado: " + java.util.Arrays.toString(selectors), last);
    }
}
