package com.testmu.framework.driver;

import com.testmu.framework.config.Config;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class DriverFactory {
  private DriverFactory() {}

  public static WebDriver create(String browser) {
    boolean ci = "true".equalsIgnoreCase(System.getenv("CI"));

    String b = (browser == null || browser.isBlank()) ? Config.defaultBrowser() : browser.trim();
    return switch (b.toLowerCase()) {
      case "firefox" -> firefox(ci);
      default -> chrome(ci);
    };
  }

  private static WebDriver chrome(boolean ci) {
    WebDriverManager.chromedriver().setup();
    ChromeOptions opt = new ChromeOptions();
    if (ci) {
      opt.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1366,900");
    }
    return new ChromeDriver(opt);
  }

  private static WebDriver firefox(boolean ci) {
    WebDriverManager.firefoxdriver().setup();
    FirefoxOptions opt = new FirefoxOptions();
    if (ci) {
      opt.addArguments("-headless");
    }
    return new FirefoxDriver(opt);
  }
}
