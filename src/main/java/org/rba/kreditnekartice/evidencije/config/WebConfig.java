package org.rba.kreditnekartice.evidencije.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
  private final AppProperties appProperties;

  public WebConfig(AppProperties appProperties) {
    this.appProperties = appProperties;
  }

  @Override
  public void addCorsMappings(CorsRegistry registry) {
    if (appProperties.corsOrigin() != null) {
      registry
          .addMapping("/**")
          .allowedOrigins(appProperties.corsOrigin())
          .allowedMethods(CorsConfiguration.ALL)
          .allowCredentials(true)
          .exposedHeaders("Content-Disposition");
    }
  }
}
