package com.course.restSpring.security;

import com.course.restSpring.entity.User;
import com.course.restSpring.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class RestSpringSecurityConfig {

    @Bean
public PasswordEncoder passwordEncoder(
    @Value("${app.jwt.key-word}") String pepper
    ) {

    BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(12);
    return new PasswordEncoder() {
        @Override
        public String encode(CharSequence rawPassword) {
            return bcrypt.encode(rawPassword + pepper);
        }

        @Override
        public boolean matches(
                CharSequence rawPassword,
                String encodedPassword) {

            return bcrypt.matches(
                rawPassword + pepper,
                encodedPassword
            );
        }
    };
}

    @Bean
    public UserDetailsService userDetailsService(UserRepository repository) {

        return username -> {

            User user = repository.findByUserName(username)
                .orElseThrow(() ->
                    new UsernameNotFoundException("Usuário não encontrado")
                );

            String[] roles = user.getRoles().toArray(new String[0]);

            return org.springframework.security.core.userdetails.User
                .withUsername(user.getUserName())
                .password(user.getPassword())
                .disabled(!Boolean.TRUE.equals(user.getEnabled()))
                .roles(roles)
                .build();
        };
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        
        http.authorizeHttpRequests(configure -> configure
            .requestMatchers(HttpMethod.POST, "/user/register").permitAll()

            .requestMatchers(HttpMethod.GET, "/student/**")
                .hasRole("EMPLOYEE")

            .requestMatchers(HttpMethod.POST, "/student/**")
                .hasRole("MANAGER")

            .requestMatchers(HttpMethod.PATCH, "/student/**")
                .hasRole("MANAGER")

            .requestMatchers(HttpMethod.DELETE, "/student/delete/**")
                .hasRole("ADMIN")

            .anyRequest().authenticated()
        );
        
        /*
        http.authorizeHttpRequests(auth -> auth
            .anyRequest().permitAll()
        );
        */

        http.httpBasic(Customizer.withDefaults());
        http.csrf(csrf -> csrf.disable());

        return http.build();
    }
}