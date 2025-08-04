package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name="Products")
@Data
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@NotBlank(message = "Name is Mandatory")
	@Size(min=3, max=10, message="name should be min 3 and max 10 char")
	private String name;
	
	@NotNull(message = "Price is Mandatory")
	@Positive(message="price should be greater than 0")
	private Double price;
	
	@NotNull(message = "Qty is Mandatory")
	@Positive(message = "Qty should be greater than 0")
	private Integer qty;
}
