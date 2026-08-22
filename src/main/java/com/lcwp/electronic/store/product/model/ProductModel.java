package com.lcwp.electronic.store.product.model;

import java.math.BigDecimal;
import java.util.Date;

import com.lcwp.electronic.store.category.model.CategoryModel;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductModel {

	private String uuid;

	private String title;

	private String name;

	private String description;

	private BigDecimal mrp;

	private BigDecimal price;

	private BigDecimal discount;

	private BigDecimal tax;

	private BigDecimal discountedPrice;

	private String imageUrl;

	private BigDecimal quantity;

	private boolean isActive;

	private boolean stock;

	private Date addedDate;
	
	private CategoryModel category;

}
