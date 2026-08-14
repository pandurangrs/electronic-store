package com.lcwp.electronic.store.category.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {

	private String uuid;

	@NotBlank
	@Size(min = 4, message = "Title must be at least 4 characters long")
	private String title;

	@NotBlank(message = "Description cannot be null")
	private String description;

	private String coverImage;
}
