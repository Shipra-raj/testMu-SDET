package com.testmu.framework.pages;

import com.testmu.framework.config.Config;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
  protected final WebDriver driver;
  protected final WebDriverWait wait;

  protected BasePage(WebDriver driver, Duration timeout) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, timeout);
  }

  protected final void openPath(String path) {
    String base = Config.uiBaseUrl();
    if (!base.endsWith("/") && !path.startsWith("/")) {
      driver.get(base + "/" + path);
      return;
    }
    driver.get(base + path);
  }

  protected final void waitVisible(By locator) {
    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected final void waitClickable(By locator) {
    wait.until(ExpectedConditions.elementToBeClickable(locator));
  }
}
