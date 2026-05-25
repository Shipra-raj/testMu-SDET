package com.testmu.framework.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.testmu.framework.config.Config;
import com.testmu.framework.driver.DriverContext;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public final class ExtentReportManager {
  private static ExtentReports extent;
  private static final ThreadLocal<ExtentTest> CURRENT = new ThreadLocal<>();

  private ExtentReportManager() {}

  public static synchronized void initOnce() {
    if (extent != null) {
      return;
    }
    try {
      Files.createDirectories(Path.of("target", "extent"));
    } catch (Exception ignored) {
      // ignore
    }

    ExtentSparkReporter spark = new ExtentSparkReporter("target/extent/index.html");
    spark.config().thumbnailForBase64(true);
    extent = new ExtentReports();
    extent.attachReporter(spark);
    extent.setSystemInfo("Framework", "Selenium 4 + Java");
    extent.setSystemInfo("UI base", Config.uiBaseUrl());

    Runtime.getRuntime()
        .addShutdownHook(
            new Thread(
                () -> {
                  try {
                    if (extent != null) {
                      extent.flush();
                    }
                  } catch (Exception ignored) {
                    // ignore
                  }
                }));
  }

  public static void startTest(String name) {
    initOnce();
    CURRENT.set(extent.createTest(name));
  }

  public static ExtentTest current() {
    return CURRENT.get();
  }

  public static void pass(String msg) {
    ExtentTest t = CURRENT.get();
    if (t != null) {
      t.pass(msg);
    }
  }

  public static void fail(Throwable t) {
    ExtentTest test = CURRENT.get();
    if (test == null) {
      return;
    }
    try {
      WebDriver d = DriverContext.get();
      if (d instanceof TakesScreenshot ts) {
        String b64 = Base64.getEncoder().encodeToString(ts.getScreenshotAs(OutputType.BYTES));
        test.addScreenCaptureFromBase64String(b64);
      }
    } catch (Exception ignored) {
      // ignore
    }
    test.fail(t);
  }

  public static void info(String msg) {
    ExtentTest t = CURRENT.get();
    if (t != null) {
      t.info(msg);
    }
  }

  public static void remove() {
    CURRENT.remove();
  }
}
