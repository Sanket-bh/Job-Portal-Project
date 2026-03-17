package com.project.jobPortal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .cors(cors -> {})
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth

                        // 🔓 Public
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/jobs", "/api/jobs/search").permitAll()

                        // 🛠 Admin
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")

                        // 🧑‍💼 Recruiter
                        .requestMatchers("/api/recruiter/**").hasRole("RECRUITER")
                        .requestMatchers("/api/applications/job/**").hasRole("RECRUITER")
                        .requestMatchers("/api/applications/*/status").hasRole("RECRUITER")
                        .requestMatchers("/api/recruiter/resume/**").hasRole("RECRUITER")


                        .requestMatchers("/api/applications/report/**")
                        .hasRole("JOB_SEEKER")

                        // 👤 Job Seeker
                        .requestMatchers(
                                "/api/user/**",
                                "/api/applications/apply",
                                "/api/applications"
                        ).hasRole("JOB_SEEKER")

                        .anyRequest().authenticated()
                )
                //  THIS LINE WAS MISSING
                .addFilterBefore(
                        jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }


}
