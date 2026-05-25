package com.testmu.framework.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
  private final By loginBlock = By.cssSelector("div.login-form");
  private final By email = By.cssSelector("div.login-form input[name='email']");
  private final By password = By.cssSelector("div.login-form input[name='password']");
  private final By loginButtonDataQa = By.cssSelector("div.login-form button[data-qa='login-button']");

  public LoginPage(WebDriver driver) {
    super(driver, Duration.ofSeconds(25));
  }

  public void open() {
    openPath("/login");
    waitVisible(By.xpath("//h2[contains(.,'Login to your account')]"));
  }

  public void login(String userEmail, String userPassword) {
    waitVisible(email);
    driver.findElement(email).clear();
    driver.findElement(email).sendKeys(userEmail);
    driver.findElement(password).clear();
    driver.findElement(password).sendKeys(userPassword);

    var buttons = driver.findElements(loginButtonDataQa);
    if (!buttons.isEmpty()) {
      buttons.get(0).click();
    } else {
      driver.findElement(By.xpath("//div[contains(@class,'login-form')]//button[normalize-space()='Login']")).click();
    }
  }

  public String loggedInBannerText() {
    waitVisible(By.partialLinkText("Logout"));
    return driver.findElement(By.xpath("//*[contains(.,'Logged in as')]")).getText();
  }

  public void assertLoginErrorContains(String snippet) {
    waitVisible(loginBlock);
    String body = driver.findElement(loginBlock).getText();
    if (!body.toLowerCase().contains(snippet.toLowerCase())) {
      throw new AssertionError("Expected login area to contain: " + snippet + " but was:\n" + body);
    }
  }

  public void logout() {
    waitClickable(By.linkText("Logout"));
    driver.findElement(By.linkText("Logout")).click();
  }
}
