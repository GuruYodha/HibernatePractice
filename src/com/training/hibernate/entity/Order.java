package com.training.hibernate.entity;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Order {

	private Long orderId;
	private LocalDate orderDate;
	private String orderType;
	private Product product;
		
	}

