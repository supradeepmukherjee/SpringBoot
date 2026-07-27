package com.supradeep.jpa.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth ->
                        auth.requestMatchers("/api/v1/auth/**").permitAll()

                                .requestMatchers(HttpMethod.GET, "/api/v1/products/admin").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.GET, "/api/v1/products", "/api/v1/products/")
                                .hasAnyRole("USER", "ADMIN")
                                .requestMatchers(HttpMethod.GET, "/api/v1/products/*").hasAnyRole("USER", "ADMIN")
                                .requestMatchers(HttpMethod.POST, "/api/v1/products").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT, "/api/v1/products/*").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE, "/api/v1/products/*").hasRole("ADMIN")

                                .requestMatchers("/api/v1/user/me").hasRole("USER")

                                .requestMatchers("/api/v1/user/**").hasRole("ADMIN")

                                .requestMatchers(HttpMethod.POST,"/api/v1/orders").hasRole("USER")
                                .requestMatchers("/api/v1/orders/my/**").hasRole("USER")

                                .requestMatchers(HttpMethod.GET,"/api/v1/orders").hasRole("ADMIN")
                                .requestMatchers("/api/v1/orders/user/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE,"/api/v1/orders/**").hasRole("ADMIN")

                                .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
//                .httpBasic(Customizer.withDefaults());

        return httpSecurity.build();
    }

//    @Bean
//    UserDetailsManager userDetailsManager(PasswordEncoder passwordEncoder) {
//        UserDetails admin = User.withUsername("Admin")
//                .roles("ADMIN")
//                .password(passwordEncoder.encode("adminpassword"))
//                .build();
//        UserDetails user = User.withUsername("Supradeep")
//                .roles("USER")
//                .password(passwordEncoder.encode("password"))
//                .build();
//        return new InMemoryUserDetailsManager(admin, user);
//    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) {
        return authConfig.getAuthenticationManager();
    }
}
