package com.lcwp.electronic.store.common.security;

import com.lcwp.electronic.store.user.model.UserModel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class JwtResponse {
	private String jwtToken;
	private UserModel userModel;
}
