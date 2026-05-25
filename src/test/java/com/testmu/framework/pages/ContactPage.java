package com.testmu.framework.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class ContactPage extends BasePage {
  private final By form = By.id("contact-us-form");

  public ContactPage(WebDriver driver) {
    super(driver, Duration.ofSeconds(25));
  }

  public void open() {
    openPath("/contact_us");
    waitVisible(By.xpath("//h2[contains(.,'Get In Touch')]"));
  }

  public void submitEmpty() {
    waitVisible(form);
    var f = driver.findElement(form);
    var submits = f.findElements(By.cssSelector("input[type='submit']"));
    if (!submits.isEmpty()) {
      submits.get(0).click();
      return;
    }
    f.findElement(By.cssSelector("button[type='submit']")).click();
  }

  public boolean emailFieldIsValueMissing() {
    waitVisible(form);
    var el = driver.findElement(form).findElement(By.cssSelector("input[name='email']"));
    Object v =
        ((JavascriptExecutor) driver).executeScript("return arguments[0].validity.valueMissing;", el);
    return Boolean.TRUE.equals(v);
  }

  public void fillAndSubmit(String name, String email, String subject, String message) {
    waitVisible(form);
    var f = driver.findElement(form);
    f.findElement(By.cssSelector("input[name='name']")).clear();
    f.findElement(By.cssSelector("input[name='name']")).sendKeys(name);
    f.findElement(By.cssSelector("input[name='email']")).clear();
    f.findElement(By.cssSelector("input[name='email']")).sendKeys(email);
    f.findElement(By.cssSelector("input[name='subject']")).clear();
    f.findElement(By.cssSelector("input[name='subject']")).sendKeys(subject);
    f.findElement(By.cssSelector("textarea[name='message']")).clear();
    f.findElement(By.cssSelector("textarea[name='message']")).sendKeys(message);
    var submits = f.findElements(By.cssSelector("input[type='submit']"));
    if (!submits.isEmpty()) {
      submits.get(0).click();
    } else {
      f.findElement(By.cssSelector("button[type='submit']")).click();
    }
  }

  public String successBannerText() {
    waitVisible(By.cssSelector(".contact-form .status.alert.alert-success"));
    return driver.findElement(By.cssSelector(".contact-form .status.alert.alert-success")).getText();
  }
}
