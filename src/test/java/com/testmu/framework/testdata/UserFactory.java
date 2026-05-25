package com.testmu.framework.testdata;

import com.testmu.framework.model.RegistrationPayload;
import java.util.concurrent.ThreadLocalRandom;

public final class UserFactory {
  private UserFactory() {}

  public static RegistrationPayload newUser() {
    long stamp = System.currentTimeMillis();
    int rnd = ThreadLocalRandom.current().nextInt(1_000_000);
    String suffix = stamp + "_" + rnd;
    return new RegistrationPayload(
        "TestMu " + suffix,
        "testmu.user." + suffix + "@example.com",
        "TestMu!Passw0rd",
        "Mr",
        "10",
        "January",
        "1990",
        "TestMu",
        "User" + suffix,
        "TestMu",
        "1 Market Street",
        "Suite 100",
        "United States",
        "94105",
        "California",
        "San Francisco",
        "4155550100");
  }
}
