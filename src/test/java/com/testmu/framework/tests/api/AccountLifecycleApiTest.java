package com.testmu.framework.tests.api;

import static org.assertj.core.api.Assertions.assertThat;

import com.testmu.framework.api.AutomationExerciseClient;
import com.testmu.framework.model.RegistrationPayload;
import org.junit.jupiter.api.Test;

class AccountLifecycleApiTest {

  @Test
  void createGetUpdateDeleteUser() {
    var api = new AutomationExerciseClient();
    var p =
        new RegistrationPayload(
            "Lifecycle User",
            "lifecycle." + System.currentTimeMillis() + "@example.com",
            "TestMu!Passw0rd",
            "Mr",
            "11",
            "February",
            "1991",
            "Life",
            "Cycle",
            "TestMu",
            "2 Market Street",
            "",
            "United States",
            "94107",
            "California",
            "San Francisco",
            "4155550200");

    assertThat(api.createAccount(p).jsonPath().getInt("responseCode")).isEqualTo(201);

    var detail = api.getUserDetailByEmail(p.email());
    assertThat(detail.getStatusCode()).isEqualTo(200);
    assertThat(detail.jsonPath().getInt("responseCode")).isEqualTo(200);
    assertThat(detail.body().asString()).containsIgnoringCase(p.email());

    var updated =
        new RegistrationPayload(
            p.name(),
            p.email(),
            p.password(),
            p.title(),
            p.birth_date(),
            p.birth_month(),
            p.birth_year(),
            p.firstname(),
            p.lastname(),
            p.company(),
            p.address1(),
            p.address2(),
            p.country(),
            p.zipcode(),
            p.state(),
            "Oakland",
            p.mobile_number());

    assertThat(api.updateAccount(updated).jsonPath().getInt("responseCode")).isEqualTo(200);

    assertThat(api.deleteAccount(p.email(), p.password()).jsonPath().getInt("responseCode")).isEqualTo(200);
  }
}
