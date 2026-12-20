package com.lcwp.electronic.store.common.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lcwp.electronic.store.common.constant.UrlMapping;
import com.lcwp.electronic.store.common.mapper.Mapper;
import com.lcwp.electronic.store.common.security.JwtHelper;
import com.lcwp.electronic.store.common.security.JwtRequest;
import com.lcwp.electronic.store.common.security.JwtResponse;
import com.lcwp.electronic.store.user.model.UserModel;
import com.lcwp.electronic.store.user.service.UserService;

@RestController
@RequestMapping(UrlMapping.BASE_URL)
public class AuthController {

	@Autowired
	private UserDetailsService userDetailsService;

	@Autowired
	private Mapper mapper;

	@Autowired
	private AuthenticationManager manager;

	@Autowired
	private UserService userService;

	@Autowired
	private JwtHelper helper;

	
	@PostMapping(UrlMapping.LOGIN)
	public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest request) {

		this.doAuthenticate(request.getEmail(), request.getPassword());
		UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
		String token = this.helper.generateToken(userDetails);

		UserModel userModel = mapper.map(userDetails, UserModel.class);

		JwtResponse jwtResponse = JwtResponse.builder().jwtToken(token).userModel(userModel).build();

		return new ResponseEntity<>(jwtResponse, HttpStatus.OK);
	}

	private void doAuthenticate(String email, String password) {
		UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, password);

		try {
			manager.authenticate(authentication);
		} catch (BadCredentialsException e) {
			throw new RuntimeException("Invalid username or password!!");
		}

	}

	@GetMapping("/current-user")
	public ResponseEntity<UserDetails> getCurrentUser(Principal principal) {

//		return new ResponseEntity<>(principal.getName(), HttpStatus.OK);
		String name = principal.getName();

		return new ResponseEntity<>(userDetailsService.loadUserByUsername(name), HttpStatus.OK);

	}

}
