package com.lcwp.electronic.store.user.model;

import java.util.HashSet;
import java.util.Set;

import com.lcwp.electronic.store.user.constant.Gender;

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
@Builder
@ToString
public class UserModel {
	
	private String uuid;

	private String name;

	private String email;

	private String password;

	private String about;
	
	private Gender gender;
	
	private String imageUrl;
	
	private Set<RoleModel> roles = new HashSet<>();

}
