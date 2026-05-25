package com.testmu.framework.tests.ui;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.testmu.framework.driver.DriverContext;
import com.testmu.framework.pages.ContactPage;
import com.testmu.framework.pages.HomePage;
import com.testmu.framework.tests.BaseTest;
import java.io.InputStream;
import org.junit.jupiter.api.Test;

class ContactFormUiTest extends BaseTest {

  @Test
  void emptyContactFormShowsHtml5Validation() {
    var home = new HomePage(DriverContext.get());
    home.openHome();
    home.goToContactUs();

    var contact = new ContactPage(DriverContext.get());
    contact.submitEmpty();
    assertThat(contact.emailFieldIsValueMissing()).isTrue();
  }

  @Test
  void contactFormHappyPath() throws Exception {
    ObjectMapper om = new ObjectMapper();
    JsonNode node;
    try (InputStream in = ContactFormUiTest.class.getResourceAsStream("/data/contact_valid.json")) {
      node = om.readTree(in);
    }

    String uniqueEmail = "testmu.contact." + System.currentTimeMillis() + "@example.com";

    var home = new HomePage(DriverContext.get());
    home.openHome();
    home.goToContactUs();

    var contact = new ContactPage(DriverContext.get());
    contact.fillAndSubmit(
        node.get("name").asText(),
        uniqueEmail,
        node.get("subject").asText(),
        node.get("message").asText());

    assertThat(contact.successBannerText()).containsIgnoringCase("Success");
  }
}
