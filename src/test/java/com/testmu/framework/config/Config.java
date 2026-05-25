package com.testmu.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Config {
  private static final Properties PROPS = new Properties();

  static {
    try (InputStream in = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (in == null) {
        throw new IllegalStateException("config.properties missing from classpath");
      }
      PROPS.load(in);
    } catch (IOException e) {
      throw new ExceptionInInitializerError(e);
    }
  }

  private Config() {}

  public static String uiBaseUrl() {
    return PROPS.getProperty("ui.baseUrl").trim();
  }

  public static String apiBaseUrl() {
    return PROPS.getProperty("api.baseUrl").trim();
  }

  public static String defaultBrowser() {
    return PROPS.getProperty("browser.default", "chrome").trim();
  }
}
