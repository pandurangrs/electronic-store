package com.lcwp.electronic.store.user.dto;

import java.util.HashSet;
import java.util.Set;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.lcwp.electronic.store.common.validate.ImageNameValid;
import com.lcwp.electronic.store.user.constant.Gender;
import com.lcwp.electronic.store.user.entity.Role;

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

	@Size(min = 4, max = 30, message = "Name must be between 4 and 20 characters")
	private String name;

	@Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Email should be valid")
	@NotEmpty(message = "Email is required!")
	private String email;

	@Size(min = 6, message = "Password must be at least 6 characters long")
	private String password;

	@NotEmpty(message = "About section cannot be empty")
	private String about;

	
	private Gender gender;

//	@ImageNameValid
	private String imageUrl;
	
	
	private Set<RoleDto> roles = new HashSet<>();
}
