package com.lcwp.electronic.store.common.security;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.lcwp.electronic.store.user.service.impl.CustomUserDetailsServiceImpl;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private Logger logger = LoggerFactory.getLogger(OncePerRequestFilter.class);

	@Autowired
	private JwtHelper jwtHelper;
	
	
	@Autowired
	private CustomUserDetailsServiceImpl customUserDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		// 1. header aa raha hai ya nahi check karenge
		// Authorization header me token aa raha hai ya nahi check karenge
		String requestHeader = request.getHeader("Authorization");
		// Bearer DFDEREFDFS45453434FDF
		logger.info("Header :", requestHeader);

		String username = null;
		String token = null;

		if (requestHeader != null && requestHeader.startsWith("Bearer")) {
			// looking good, ab token ko extract karenge
			// Bearer token ko split karenge aur token ko extract karenge

			token = requestHeader.substring(7);
			try {
				username = jwtHelper.getUsernameFromToken(token);
			} catch (IllegalArgumentException e) {
				logger.info("Illegal Argument while fetching the username!!");
				e.printStackTrace();
			} catch (ExpiredJwtException e) {
				logger.info("Given jwt token is expired!!");
				e.printStackTrace();

			} catch (MalformedJwtException e) {
				logger.info("Some changed has done in token!! Invalid Token");
				e.printStackTrace();

			} catch (Exception e) {
				logger.info("Internal Server Error!!");
				e.printStackTrace();
			}

		} else {
			logger.info("Invalid Header Value!!");
		}

		if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			logger.info("username is not null and security context holder is null");

			// means username is valid and security context holder is null, so we can set
			// the authentication in security context holder

			// fetch user details from username and set the authentication in security
			// context holder
			UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);
			
			Boolean validateToken = this.jwtHelper.validateToken(token, userDetails);
			
			if(validateToken) {
				// set the authentication in security context holder
			
				
				UsernamePasswordAuthenticationToken authentication=
						new UsernamePasswordAuthenticationToken(userDetails,null, userDetails.getAuthorities());
				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authentication);
				
			}else {
				logger.info("Validation failed for token!!");
			}
			
		}
		filterChain.doFilter(request, response);
	}

}
