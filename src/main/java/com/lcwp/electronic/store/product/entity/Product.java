package com.lcwp.electronic.store.product.entity;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.lcwp.electronic.store.category.entity.Category;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column
	private String uuid;

	@Column
	private String title;

	@Column
	private String name;

	@Column(columnDefinition = "TEXT")
	private String description;

	@Column
	private BigDecimal mrp;

	@Column
	private BigDecimal price;

	@Column
	private BigDecimal discount;

	@Column
	private BigDecimal tax;
 
	@Column
	private BigDecimal discountedPrice;
	
	@Column
	private String imageUrl;

	@Column
	private BigDecimal quantity;

	@Column
	private boolean isActive;

	@Column
	private boolean stock;

	@Column
	private Date addedDate;
	
	@ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
	@JoinColumn(name = "category_id")
	private Category category;

}
