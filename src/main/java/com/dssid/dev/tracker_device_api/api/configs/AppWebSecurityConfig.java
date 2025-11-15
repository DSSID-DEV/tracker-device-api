package com.dssid.dev.tracker_device_api.api.configs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

import static com.dssid.dev.tracker_device_api.api.configs.ApiConstants.*;

@EnableWebSecurity
@Configuration
public class AppWebSecurityConfig {

    @Autowired
    private AppConfigFilter appConfigFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                        .csrf(csrf -> csrf.disable())
                                .addFilterBefore(appConfigFilter, UsernamePasswordAuthenticationFilter.class)
                                        .authorizeHttpRequests(auth ->
                                                auth.requestMatchers("/auth/**").permitAll()
                                                        .anyRequest().authenticated()
                                        );



        return http.build();
    }

    private CorsConfigurationSource corsConfigurationSource() {

        var config = new CorsConfiguration();

        config.setAllowedOrigins(List.of("*"));
        config.setAllowedHeaders(METHODS);
        config.setAllowedHeaders(ALLOWED_HEADERS);
        config.setExposedHeaders(List.of(AUTHORIZATION, REFLESH_TOKEN));
        config.setMaxAge(1_000L);

        var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return source;
    }
}
