package com.testmu.framework.tests.smoke;

import static org.assertj.core.api.Assertions.assertThat;

import com.testmu.framework.config.Config;
import com.testmu.framework.driver.DriverFactory;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

class CrossBrowserSmokeTest {

  static Stream<String> browsers() {
    if ("true".equalsIgnoreCase(System.getenv("CI"))) {
      return Stream.of("chrome", "firefox");
    }
    return Stream.of("chrome");
  }

  @ParameterizedTest(name = "home_smoke_{0}")
  @MethodSource("browsers")
  void homePageLoadsInMultipleBrowsers(String browser) {
    WebDriver driver = DriverFactory.create(browser);
    try {
      driver.get(Config.uiBaseUrl() + "/");
      List<?> imgs =
          driver.findElements(
              By.xpath("//img[contains(translate(@alt,'AUTOMATION','automation'),'automation practice')]"));
      assertThat(imgs).isNotEmpty();
    } finally {
      driver.quit();
    }
  }
}
