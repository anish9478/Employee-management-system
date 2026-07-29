package com.example.employee_management_system.configuration;

import com.example.employee_management_system.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf-> csrf.disable()).
                authorizeHttpRequests(auth-> auth
                        .requestMatchers("/auth/**","/swagger-ui/**","/v3/api-docs/**","/images/**")
                        .permitAll()
//                        FOR USING GET METHOD
                        .requestMatchers(HttpMethod.GET,"/employees/**")
                        .hasAnyRole("ADMIN","USER")
//                                FOR USING POST METHOD
                                .requestMatchers(HttpMethod.POST,"/employees/**")
                                .hasRole("ADMIN")
//                        FOR USING PUT/UPDATE , METHOD
                                .requestMatchers(HttpMethod.PUT,"/employees/**")
                                .hasRole("ADMIN")
//                        FOR USING DELETE METHOD
                                .requestMatchers(HttpMethod.DELETE,"/employees/**")
                                .hasRole("ADMIN")

                        .anyRequest().authenticated()
                ).httpBasic(Customizer.withDefaults())
                .addFilterBefore(
                        jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class
                );
        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
