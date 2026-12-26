package com.lcwp.electronic.store.common.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.filter.CorsFilter;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.cors.CorsConfiguration;

import com.lcwp.electronic.store.common.security.JwtAuthenticationEntryPoint;
import com.lcwp.electronic.store.common.security.JwtAuthenticationFilter;

@Configuration
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

	@Autowired
	private UserDetailsService userDetailsService;

	@Autowired
	private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

	@Autowired
	private JwtAuthenticationFilter authenticationFilter;

	// UserDetails -represents userdetails
	// UserDetailsService - is an interface which is used to load user-specific
	// data. get loadUserByUsername
	// DaoAuthenticationProvider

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
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

//		http.authorizeRequests().anyRequest().authenticated().and().formLogin().loginPage("login.html")
//				.loginProcessingUrl("/process-url").defaultSuccessUrl("/dashboard").failureUrl("error").and().logout()
//				.logoutUrl("/logout");
//		return http.build();

//		http.csrf().disable().cors().disable().authorizeRequests().anyRequest().authenticated().and().httpBasic();
//
//		return http.build();

//		http.csrf().disable().cors().disable().authorizeRequests().antMatchers("/api/v1/login").permitAll()
//				.antMatchers(HttpMethod.POST, "/api/v1/users").permitAll().antMatchers("/api/v1/google").permitAll()
//				.antMatchers(HttpMethod.DELETE, "/api/v1/users/**").hasRole("ADMIN")
//
//				.anyRequest().authenticated().and().exceptionHandling()
//				.authenticationEntryPoint(jwtAuthenticationEntryPoint).and().sessionManagement()
//				.sessionCreationPolicy(SessionCreationPolicy.STATELESS);

		http.csrf().disable().cors().and().authorizeRequests().antMatchers("/api/v1/login").permitAll()
				.antMatchers(HttpMethod.POST, "/api/v1/users").permitAll().antMatchers("/api/v1/google").permitAll()
				.antMatchers(HttpMethod.DELETE, "/api/v1/users/**").hasRole("ADMIN")
				.anyRequest().authenticated().and().exceptionHandling()
				.authenticationEntryPoint(jwtAuthenticationEntryPoint).and().sessionManagement()
				.sessionCreationPolicy(SessionCreationPolicy.STATELESS);

		http.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}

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

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration builder) throws Exception {
		return builder.getAuthenticationManager();
	}

	// CROS Registration configuration
	@Bean
	public FilterRegistrationBean crosFilter() {

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		CorsConfiguration configuration = new CorsConfiguration();

		configuration.setAllowCredentials(true);
//		configuration.setAllowedOrigins(Arrays.asList("https://domain1.com","http://localhost:4200"));
		configuration.addAllowedOriginPattern("*");
		configuration.addAllowedHeader("Authorization");
		configuration.addAllowedHeader("Content-Type");
		configuration.addAllowedHeader("Accept");
		configuration.addAllowedMethod("GET");
		configuration.addAllowedMethod("POST");
		configuration.addAllowedMethod("PUT");
		configuration.addAllowedMethod("DELETE");
		configuration.addAllowedMethod("OPTIONS");
		configuration.setMaxAge(3600L);

		source.registerCorsConfiguration("/**", configuration);

		FilterRegistrationBean filterRegistrationBean = new FilterRegistrationBean(new CorsFilter(source));
		filterRegistrationBean.setOrder(-100);
		return filterRegistrationBean;
	}

}
