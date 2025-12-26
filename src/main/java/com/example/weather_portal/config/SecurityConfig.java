package com.example.weather_portal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // ===== ДОСТУП ДЛЯ ВСЕХ (ПОСЕТИТЕЛЬ) =====
                        .requestMatchers(
                                "/",
                                "/fuel",
                                "/fuel/**",
                                "/news",
                                "/news/**",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/register",
                                "/login",
                                "/uploads/**"
                        ).permitAll()

                        // ===== ТОЛЬКО USER+ =====
                        .requestMatchers(
                                "/profile/**",
                                "/user/**"
                        ).hasAnyRole("USER", "MODERATOR", "ADMIN")

                        // ===== ТОЛЬКО MODERATOR+ =====
                        .requestMatchers("/moderator/**")
                        .hasAnyRole("MODERATOR", "ADMIN")

                        // ===== ТОЛЬКО ADMIN =====
                        .requestMatchers("/admin/**")
                        .hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/profile", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }

}
