package com.lcwp.electronic.store.user.model;

import com.lcwp.electronic.store.user.constant.Gender;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserModel {
	
	private String uuid;

	private String name;

	private String email;

	private String password;

	private String about;
	
	private Gender gender;
	
	private String imageUrl;

}
