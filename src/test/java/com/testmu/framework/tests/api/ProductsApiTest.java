package com.testmu.framework.tests.api;

import static org.assertj.core.api.Assertions.assertThat;

import com.testmu.framework.api.AutomationExerciseClient;
import org.junit.jupiter.api.Test;

class ProductsApiTest {

  @Test
  void productsListReturnsQuicklyAndLooksValid() {
    var api = new AutomationExerciseClient();

    long t0 = System.currentTimeMillis();
    var res = api.getProductsList();
    long ms = System.currentTimeMillis() - t0;

    assertThat(res.getStatusCode()).isEqualTo(200);
    assertThat(ms).isLessThan(10_000);

    assertThat(res.jsonPath().getInt("responseCode")).isEqualTo(200);
    assertThat(res.jsonPath().getList("products")).isNotEmpty();

    String firstName = res.jsonPath().getString("products[0].name");
    assertThat(firstName).isNotBlank();
  }

  @Test
  void searchProductReturnsResults() {
    var api = new AutomationExerciseClient();
    var res = api.searchProduct("top");
    assertThat(res.getStatusCode()).isEqualTo(200);
    assertThat(res.jsonPath().getInt("responseCode")).isEqualTo(200);
  }
}
