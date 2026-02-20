package com.training.hibernate.entity;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Product {

	
	private long prodId;
	private String prodName;
	private String prodDesc;
	private double price;
	private List<Order> orders;


}
