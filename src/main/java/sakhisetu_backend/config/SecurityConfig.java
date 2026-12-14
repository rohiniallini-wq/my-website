
package sakhisetu_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                    "/",
                    "/*.html",
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/assets/**",
                    "/favicon.ico",
                    "/error"
                ).permitAll()

                .requestMatchers(
                    "/hello",
                    "/api/users/register",
                    "/api/users/login"
                ).permitAll()

                // Public guidance information
                .requestMatchers(
                    HttpMethod.GET, "/api/guidance", "/api/guidance/**"
                ).permitAll()

                // Public state and district information
                .requestMatchers(
                    HttpMethod.GET, "/api/states", "/api/states/**"
                ).permitAll()
                .requestMatchers(
    HttpMethod.GET, "/api/helplines", "/api/helplines/**"
).permitAll()

                // Other APIs require authentication
                .anyRequest().authenticated()
            )
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}
