package com.lcwp.electronic.store.user.dto;

import com.lcwp.electronic.store.user.constant.Gender;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {

	private String name;

	private String email;

	private String password;

	private String about;

	private Gender gender;

	private String imageUrl;
}
