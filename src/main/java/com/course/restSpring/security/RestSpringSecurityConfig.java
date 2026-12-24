package com.course.restSpring.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class RestSpringSecurityConfig {
 
    @Bean
    public InMemoryUserDetailsManager userDetailsManager() {

        UserDetails user1 = User.builder()
                            .username("felipe")
                            .password("{noop}teste")
                            .roles("EMPLOYER")
                            .build();
        
        UserDetails user2 = User.builder()
                            .username("joao")
                            .password("{noop}abc")
                            .roles("EMPLOYER","ADMIN")
                            .build();
        
        UserDetails user3 = User.builder()
                            .username("tiago")
                            .password("{noop}123")
                            .roles("EMPLOYER","MANAGER")
                            .build();

        return new InMemoryUserDetailsManager(user1,user2,user3);
    }

}