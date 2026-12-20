package com.lcwp.electronic.store.common.security;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

//Security old - 2nd step


@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

	// Hamare koi bhi authorized api ko access karne ke liye koi unauthorized
	// request aayega to ye method call hoga aur ye method response me 401 error
	// code bhej dega.
	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		PrintWriter writer = response.getWriter();
		writer.write("Access Denied:"+authException.getMessage());

	}

}
