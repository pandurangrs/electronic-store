package com.lcwp.electronic.store.common.controller;

import java.io.IOException;
import java.security.Principal;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken.Payload;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.lcwp.electronic.store.common.constant.UrlMapping;
import com.lcwp.electronic.store.common.mapper.Mapper;
import com.lcwp.electronic.store.common.security.JwtHelper;
import com.lcwp.electronic.store.common.security.JwtRequest;
import com.lcwp.electronic.store.common.security.JwtResponse;
import com.lcwp.electronic.store.user.dto.UserDto;
import com.lcwp.electronic.store.user.entity.User;
import com.lcwp.electronic.store.user.model.UserModel;
import com.lcwp.electronic.store.user.service.UserService;

@RestController
@RequestMapping(UrlMapping.BASE_URL)
//@CrossOrigin("*")
//@CrossOrigin(origins = "http://localhost:4200",
//allowedHeaders = "Authorization",
//methods = {RequestMethod.GET,RequestMethod.POST},
//maxAge = 3600)
public class AuthController {

	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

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

	@Value("${google.client.id}")
	private String googleClientId;

	@Value("${new.password}")
	private String newPassword;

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
	
	
	
// Angular  liabrary :angularx social login 
//	npm i @abacritt/angularx-social-login Or npm install @abacritt/angularx-social-login@2.5.1


	@PostMapping("/google")
	public ResponseEntity<JwtResponse> loginWithGoogle(@RequestBody Map<String, Object> data) throws IOException {

		// get then id token from request
		String idToken = data.get("idToken").toString();

		NetHttpTransport netHttpTransport = new NetHttpTransport();
		JacksonFactory jacksonFactory = JacksonFactory.getDefaultInstance();

		GoogleIdTokenVerifier.Builder verifier = new GoogleIdTokenVerifier.Builder(netHttpTransport, jacksonFactory)
				.setAudience(Collections.singleton(googleClientId));

		GoogleIdToken googleIdToken = GoogleIdToken.parse(verifier.getJsonFactory(), idToken);

		Payload payload = googleIdToken.getPayload();

		logger.info("payload info : ", payload);

		String email = payload.getEmail();
		User user = null;

		Optional<User> userData = userService.getTheUserByEmail(email);
	
		if(userData.isPresent()) {
			user=userData.get();
		}else {
			user = this.saveUser(email, data.get("name").toString(), data.get("photoUrl").toString());
	
		}
		
		
//		if (user == null) {
//			user = this.saveUser(email, data.get("name").toString(), data.get("photoUrl").toString());
//		}

		ResponseEntity<JwtResponse> jwtResponseEntity = this
				.login(JwtRequest.builder().email(user.getEmail()).password(newPassword).build());

		return jwtResponseEntity;
	}

	private User saveUser(String email, String name, String photoUrl) {
		String pass=newPassword;
		UserDto userDto = UserDto.builder().email(email).name(name).password(newPassword).imageUrl(photoUrl)
				.roles(new HashSet<>()).build();

		UserModel userModel = userService.createUser(userDto);
		return mapper.map(userModel, User.class);
	}

}
