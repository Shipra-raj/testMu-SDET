package com.testmu.framework.tests.ui;

import static org.assertj.core.api.Assertions.assertThat;

import com.testmu.framework.api.AutomationExerciseClient;
import com.testmu.framework.driver.DriverContext;
import com.testmu.framework.pages.HomePage;
import com.testmu.framework.pages.LoginPage;
import com.testmu.framework.pages.ProductsPage;
import com.testmu.framework.testdata.UserFactory;
import com.testmu.framework.tests.BaseTest;
import org.junit.jupiter.api.Test;

class ProductsDashboardUiTest extends BaseTest {

  @Test
  void addProductToCartFromProductsPage() {
    var api = new AutomationExerciseClient();
    var user = UserFactory.newUser();
    assertThat(api.createAccount(user).jsonPath().getInt("responseCode")).isEqualTo(201);

    try {
      var home = new HomePage(DriverContext.get());
      home.openHome();
      home.goToSignupLogin();

      var login = new LoginPage(DriverContext.get());
      login.login(user.email(), user.password());

      home.goToProducts();
      var products = new ProductsPage(DriverContext.get());
      products.assertHeadingVisible();
      products.addFirstProductToCart();
      products.openCart();
      products.assertCartHasAtLeastOneItem();
    } finally {
      api.deleteAccount(user.email(), user.password());
    }
  }
}
