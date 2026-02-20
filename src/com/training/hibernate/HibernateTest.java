package com.training.hibernate;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.training.hibernate.entity.Order;
import com.training.hibernate.entity.Product;
import com.training.hibernate.util.HibernateUtil;

public class HibernateTest {

	public static void main(String[] args) {
		
		Session session = (Session) HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = session.beginTransaction();
		//create
		Product product = new Product();
		product.setProdName("Laptop");
		product.setProdDesc("Electronics");
		product.setPrice(2000);
		session.persist(product);
		
		Order order = new Order();
		order.setOrderDate(LocalDate.now());
		order.setOrderType("new");
		order.setProduct(product);
		session.persist(order);
		transaction.commit();
//		
//		Product product = session.get(Product.class, 1);
//		System.out.println(product.getName);
		
		List<Product> products = session.createQuery("from Product",Product.class).list();
		for(Product p:products) {
			System.out.println(p.getProdName()+" - "+p.getPrice());
		}
		
//		transaction.commit();
		session.close();
	}

}
