package com.rpa.core;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.Supplier;

public final class Observability {
    private static final Logger log = LoggerFactory.getLogger(Observability.class);
    private Observability() {}

    public static <T> T runObserved(String botName, WebDriver driver, Supplier<T> action) {
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH-mm-ss"));
        Path runDir = Paths.get("runs", ts + "_" + botName);
        try { Files.createDirectories(runDir); } catch (IOException ignored) {}

        try {
            T r = action.get();
            log.info("bot_ok bot={} runDir={}", botName, runDir);
            return r;
        } catch (Exception e) {
            try {
                byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Files.write(runDir.resolve("screenshot.png"), png);
                Files.writeString(runDir.resolve("page_source.html"), driver.getPageSource());
                Files.writeString(runDir.resolve("error.txt"), e.toString());
            } catch (Exception ignored) {}
            log.error("bot_fail bot={} runDir={} error={}", botName, runDir, e.toString());
            throw new RuntimeException(e);
        }
    }
}
