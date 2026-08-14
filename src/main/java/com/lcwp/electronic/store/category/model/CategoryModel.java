package com.lcwp.electronic.store.category.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryModel {

	private String uuid;

	private String title;

	private String description;

	private String coverImage;
}
