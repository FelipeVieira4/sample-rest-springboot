package com.course.restSpring.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class RestSpringSecurityConfig {
 
    @Bean
    public InMemoryUserDetailsManager userDetailsManager() {

        UserDetails user1 = User.builder()
                            .username("felipe")
                            .password("{noop}teste")
                            .roles("EMPLOYEE")
                            .build();
        
        UserDetails user2 = User.builder()
                            .username("joao")
                            .password("{noop}abc")
                            .roles("EMPLOYEE","ADMIN")
                            .build();
        
        UserDetails user3 = User.builder()
                            .username("tiago")
                            .password("{noop}123")
                            .roles("EMPLOYEE","MANAGER")
                            .build();

        return new InMemoryUserDetailsManager(user1,user2,user3);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(configure ->
    configure
        .requestMatchers(HttpMethod.GET, "/student/**").hasRole("EMPLOYEE")
        .requestMatchers(HttpMethod.POST, "/student/**").hasRole("MANAGER")
        .requestMatchers(HttpMethod.PATCH, "/student/**").hasRole("MANAGER")
        .requestMatchers(HttpMethod.DELETE, "/student/delete/**").hasRole("ADMIN")
        .anyRequest().authenticated()
);

        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());

        return http.build();
    }
}