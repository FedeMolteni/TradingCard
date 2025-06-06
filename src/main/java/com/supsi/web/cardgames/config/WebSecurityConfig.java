package com.supsi.web.cardgames.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http.csrf(AbstractHttpConfigurer::disable)
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/", true) // di default forzo il redirect alla home
                        .failureUrl("/login?error")
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .permitAll())
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/", "/home-table").permitAll()
                        .requestMatchers("/login", "/register").permitAll()
                        .requestMatchers("/card/new").authenticated()
                        // per fare un edit o delete devo essere admin
                        .requestMatchers("/card/*/edit").hasRole("ADMIN")
                        .requestMatchers("/card/*/delete").hasRole("ADMIN")
                        // ---------------------------------------------
                        .requestMatchers("/card/**").permitAll()
                        .requestMatchers("/cards/**").permitAll()
                        // NON TOCCARE QUESTE QUA SOTTO, altrimenti non viene caricato bootstrap e i font
                        .requestMatchers("/css/**").permitAll()
                        .requestMatchers("/webjars/**").permitAll()
                        .requestMatchers("/fonts/**").permitAll()
                        .requestMatchers("/scripts/**").permitAll() // aggiunto questo perchè non funzionava lo script
                        .anyRequest().authenticated()
                )
                .build();
    }

    @Bean
    PasswordEncoder BCPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }
}


