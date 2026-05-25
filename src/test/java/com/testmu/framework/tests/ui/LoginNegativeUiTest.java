package com.testmu.framework.tests.ui;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.testmu.framework.driver.DriverContext;
import com.testmu.framework.pages.LoginPage;
import com.testmu.framework.tests.BaseTest;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LoginNegativeUiTest extends BaseTest {

  static class Row {
    public String email;
    public String password;
    public String expectedSnippet;
  }

  static Stream<Arguments> cases() throws Exception {
    ObjectMapper om = new ObjectMapper();
    try (InputStream in = LoginNegativeUiTest.class.getResourceAsStream("/data/login_negative.json")) {
      List<Row> rows = om.readValue(in, new TypeReference<>() {});
      return rows.stream().map(r -> Arguments.of(r.email, r.password, r.expectedSnippet));
    }
  }

  @ParameterizedTest(name = "login_negative_case")
  @MethodSource("cases")
  void invalidLoginShowsMessage(String email, String password, String expectedSnippet) {
    var login = new LoginPage(DriverContext.get());
    login.open();
    login.login(email, password);
    login.assertLoginErrorContains(expectedSnippet);
  }
}
