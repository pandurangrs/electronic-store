package com.lcwp.electronic.store.common.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

	@Autowired
	private UserDetailsService userDetailsService;

	// UserDetails -represents userdetails
	// UserDetailsService - is an interface which is used to load user-specific
	// data. get loadUserByUsername
	//DaoAuthenticationProvider

//	@Bean
//	public UserDetailsService userDetailsService() {
//
//		UserDetails normalUser = User.builder().username("pandurang").password(passwordEncoder().encode("Pandurang@123")).roles("NORMAL").build();
//
//		UserDetails admin = User.builder().username("admin").password(passwordEncoder().encode("Admin@123")).roles("ADMIN").build();
//
//		// Create user
////    InMemoryUserDetailsManager - is implementation class of UserDetailsService interface which is used to create user details in memory.
//
//		return new InMemoryUserDetailsManager(normalUser, admin);
//	}

	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
		daoAuthenticationProvider.setUserDetailsService(userDetailsService);
		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

		return daoAuthenticationProvider;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {

		return new BCryptPasswordEncoder();
	}

}
