package com.example.demo.config;

import com.example.demo.service.MyUserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    public MyUserService userService() {
        return new MyUserService();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // эти пути доступны без логина
                        .requestMatchers("/auth/**", "/h2-console/**", "/css/**", "/js/**").permitAll()
                        .anyRequest().authenticated()                                      // всё остальное — только после логина
                )
                .formLogin(Customizer.withDefaults())     // красивая форма логина от Spring
                .httpBasic(Customizer.withDefaults())     // + можно ещё через Basic Auth
                .csrf(csrf -> csrf.disable())             // пока выключаем (для простоты и h2-console)
                .headers(headers -> headers.frameOptions(frame -> frame.disable()));
        return http.build();
    }
}