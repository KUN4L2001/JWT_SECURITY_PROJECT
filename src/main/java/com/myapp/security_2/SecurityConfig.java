package com.myapp.security_2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .authorizeHttpRequests()
                .antMatchers("/member").hasRole("MEMBER")
                .antMatchers("/admin").hasRole("ADMIN")
                .anyRequest().permitAll()
                .and()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS); //JWT

        return http.build();
    }

//	@Override
//	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
//		// From Database
//
//		auth.userDetailsService(myService).passwordEncoder(bCryptPasswordEncoder());
////		auth
////		.inMemoryAuthentication()
////		.withUser("admin123")
////		.password("{bcrypt}" + bCryptPasswordEncoder().encode("admin333"))
////		.roles("ADMIN")
////		.and()
////		.withUser("member123")
////		.password("{bcrypt}" + bCryptPasswordEncoder().encode("member333"))
////		.roles("MEMBER");
//	}

	@Bean
	public BCryptPasswordEncoder bCryptPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
