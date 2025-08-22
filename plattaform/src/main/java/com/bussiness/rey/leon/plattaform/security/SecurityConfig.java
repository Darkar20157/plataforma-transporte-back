package com.bussiness.rey.leon.plattaform.security;

import com.bussiness.rey.leon.plattaform.service.users.UserService;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(JwtUtil jwtUtil, UserService userService) {
        return new JwtAuthenticationFilter(jwtUtil, userService);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthenticationFilter) throws Exception {
        http
                .cors(Customizer.withDefaults()) // 👈 Esto activa el CORS con tu bean
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/uploads/**").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/fuec/fuec-nro/**").permitAll()
                        .requestMatchers("/api/third-party/**").hasAnyRole("ADMIN", "EMPLOYEE")
                        .requestMatchers("/api/owner/**").hasAnyRole("ADMIN", "EMPLOYEE")
                        .requestMatchers("/api/driver/**").hasAnyRole("ADMIN", "EMPLOYEE", "DRIVER")
                        .requestMatchers("/api/administrative/**").hasAnyRole("ADMIN", "EMPLOYEE")
                        .requestMatchers("/api/client/**").hasAnyRole("ADMIN", "EMPLOYEE")
                        .requestMatchers("/api/provider/**").hasAnyRole("ADMIN", "EMPLOYEE")
                        .requestMatchers("/api/user/**").hasAnyRole("ADMIN", "EMPLOYEE")
                        .requestMatchers("/api/vehicle/**").hasAnyRole("ADMIN", "EMPLOYEE")
                        .requestMatchers("/api/contract/**").hasAnyRole("ADMIN", "EMPLOYEE")
                        .requestMatchers("/api/fuec/**").hasAnyRole("ADMIN", "EMPLOYEE", "DRIVER")
                        .anyRequest().authenticated()
                )
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    // CORS global config si no usas WebMvcConfigurer
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of(
                "http://localhost:3000",
                "http://localhost:4200",
                "https://dev.transportesreyleon.com",
                "https://transportesreyleon.com"
        ));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{
        return configuration.getAuthenticationManager();
    }
}