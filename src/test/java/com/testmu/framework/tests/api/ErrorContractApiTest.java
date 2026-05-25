package com.testmu.framework.tests.api;

import static org.assertj.core.api.Assertions.assertThat;

import com.testmu.framework.api.AutomationExerciseClient;
import org.junit.jupiter.api.Test;

class ErrorContractApiTest {

  @Test
  void postProductsListIsNotAllowed() {
    var api = new AutomationExerciseClient();
    var res = api.postProductsList();
    assertThat(res.getStatusCode()).isEqualTo(200);
    assertThat(res.jsonPath().getInt("responseCode")).isEqualTo(405);
  }

  @Test
  void searchProductMissingParam() {
    var api = new AutomationExerciseClient();
    var res = api.searchProductMissingParam();
    assertThat(res.getStatusCode()).isEqualTo(200);
    assertThat(res.jsonPath().getInt("responseCode")).isEqualTo(400);
  }
}
