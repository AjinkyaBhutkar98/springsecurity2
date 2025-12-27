package com.example.springsecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{

        httpSecurity.
                //every request needs to be authenticated
                authorizeHttpRequests(auth->auth.
                        requestMatchers("/public/**","/auth/**").permitAll().
                        requestMatchers("/admin/**").hasAnyRole("ADMIN").

                        anyRequest().authenticated()).
                        //disable csrf by this code
                        csrf(csrf->csrf.disable()).
                sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
                //below line uses default spring security login page
//                formLogin(Customizer.withDefaults());

        return httpSecurity.build();
    }

//    @Bean
//    UserDetailsService userDetailsService(){
//
//        UserDetails adminUser=User
//                .withUsername("ajinkya1")
//                .password(bCryptPasswordEncoder().encode("ajinkya123"))
//                .roles("ADMIN").
//                build();
//
//        UserDetails normalUser=User
//                .withUsername("ajinkya2")
//                .password(bCryptPasswordEncoder().encode("ajinkya123"))
//                .roles("NORMAL").
//                build();
//
//        return new InMemoryUserDetailsManager(normalUser,adminUser);
//    }

    @Bean
    BCryptPasswordEncoder bCryptPasswordEncoder(){

        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{
        return configuration.getAuthenticationManager();
    }
}
