package com.testmu.framework.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
  public ProductsPage(WebDriver driver) {
    super(driver, Duration.ofSeconds(25));
  }

  public void assertHeadingVisible() {
    waitVisible(By.xpath("//h2[contains(.,'All Products')]"));
  }

  public void addFirstProductToCart() {
    waitClickable(By.cssSelector(".productinfo a.add-to-cart"));
    driver.findElements(By.cssSelector(".productinfo a.add-to-cart")).get(0).click();

    // modal after add
    waitClickable(By.cssSelector(".modal-content button.btn-success"));
    driver.findElement(By.cssSelector(".modal-content button.btn-success")).click();
  }

  public void openCart() {
    waitClickable(By.partialLinkText("Cart"));
    driver.findElement(By.partialLinkText("Cart")).click();
    waitVisible(By.id("cart_info"));
  }

  public void assertCartHasAtLeastOneItem() {
    waitVisible(By.id("cart_info_table"));
    int n = driver.findElements(By.cssSelector("#cart_info_table .cart_description")).size();
    if (n < 1) {
      throw new AssertionError("Expected cart to have items, found: " + n);
    }
  }
}
