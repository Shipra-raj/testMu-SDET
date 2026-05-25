package com.testmu.framework.tests.api;

import static org.assertj.core.api.Assertions.assertThat;

import com.testmu.framework.api.AutomationExerciseClient;
import com.testmu.framework.testdata.UserFactory;
import org.junit.jupiter.api.Test;

class AuthApiTest {

  @Test
  void verifyLoginHappyPath() {
    var api = new AutomationExerciseClient();
    var user = UserFactory.newUser();
    assertThat(api.createAccount(user).jsonPath().getInt("responseCode")).isEqualTo(201);
    try {
      var res = api.verifyLogin(user.email(), user.password());
      assertThat(res.getStatusCode()).isEqualTo(200);
      assertThat(res.jsonPath().getInt("responseCode")).isEqualTo(200);
      assertThat(res.body().asString()).containsIgnoringCase("exists");
    } finally {
      api.deleteAccount(user.email(), user.password());
    }
  }

  @Test
  void verifyLoginInvalidUser() {
    var api = new AutomationExerciseClient();
    var res = api.verifyLogin("missing_user_" + System.currentTimeMillis() + "@example.com", "Wrong!123");
    assertThat(res.jsonPath().getInt("responseCode")).isEqualTo(404);
    assertThat(res.body().asString()).containsIgnoringCase("not found");
  }
}
