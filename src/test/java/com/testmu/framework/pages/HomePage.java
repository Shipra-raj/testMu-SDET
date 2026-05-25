package com.testmu.framework.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
  private final By logo =
      By.xpath("//img[contains(translate(@alt,'AUTOMATION','automation'),'automation practice')]");

  public HomePage(WebDriver driver) {
    super(driver, Duration.ofSeconds(25));
  }

  public void openHome() {
    openPath("/");
    waitVisible(logo);
  }

  public void goToSignupLogin() {
    waitClickable(By.partialLinkText("Signup / Login"));
    driver.findElement(By.partialLinkText("Signup / Login")).click();
    waitVisible(By.xpath("//h2[contains(.,'Login to your account')]"));
  }

  public void goToProducts() {
    waitClickable(By.partialLinkText("Products"));
    driver.findElement(By.partialLinkText("Products")).click();
    waitVisible(By.xpath("//h2[contains(.,'All Products')]"));
  }

  public void goToContactUs() {
    waitClickable(By.partialLinkText("Contact us"));
    driver.findElement(By.partialLinkText("Contact us")).click();
    waitVisible(By.xpath("//h2[contains(.,'Get In Touch')]"));
  }
}
