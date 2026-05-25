package com.testmu.framework.support;

import com.testmu.framework.config.Config;
import com.testmu.framework.driver.DriverContext;
import com.testmu.framework.driver.DriverFactory;
import com.testmu.framework.reporting.ExtentReportManager;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.WebDriver;

public final class SeleniumSupportExtension implements BeforeEachCallback, AfterEachCallback {
  @Override
  public void beforeEach(ExtensionContext context) {
    ExtentReportManager.initOnce();

    String browser = System.getProperty("browser");
    if (browser == null || browser.isBlank()) {
      browser = Config.defaultBrowser();
    }

    WebDriver driver = DriverFactory.create(browser);
    driver.manage().window().maximize();
    DriverContext.set(driver);

    ExtentReportManager.startTest(context.getDisplayName());
  }

  @Override
  public void afterEach(ExtensionContext context) {
    try {
      context
          .getExecutionException()
          .ifPresentOrElse(ExtentReportManager::fail, () -> ExtentReportManager.pass("PASS"));
    } finally {
      ExtentReportManager.remove();
      DriverContext.quit();
    }
  }
}
