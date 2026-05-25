package com.testmu.framework.tests.integration;

import static org.assertj.core.api.Assertions.assertThat;

import com.testmu.framework.api.AutomationExerciseClient;
import com.testmu.framework.driver.DriverContext;
import com.testmu.framework.pages.LoginPage;
import com.testmu.framework.testdata.UserFactory;
import com.testmu.framework.tests.BaseTest;
import org.junit.jupiter.api.Test;

/**
 * End-to-end flow across layers: create user via API, confirm auth API, validate UI session, cleanup via API.
 */
class CreateUserApiThenLoginUiTest extends BaseTest {

  @Test
  void apiCreatedUserCanLoginInUi() {
    var api = new AutomationExerciseClient();
    var user = UserFactory.newUser();

    assertThat(api.createAccount(user).jsonPath().getInt("responseCode")).isEqualTo(201);

    var verify = api.verifyLogin(user.email(), user.password());
    assertThat(verify.getStatusCode()).isEqualTo(200);
    assertThat(verify.body().asString()).containsIgnoringCase("exists");

    try {
      var login = new LoginPage(DriverContext.get());
      login.open();
      login.login(user.email(), user.password());

      String banner = login.loggedInBannerText();
      assertThat(banner).containsIgnoringCase("Logged in as");
      assertThat(banner).containsIgnoringCase(user.name());
    } finally {
      api.deleteAccount(user.email(), user.password());
    }
  }
}
