package com.project.shahil;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.project.shahil.dto.customer.Cart;
import com.project.shahil.dto.customer.Customer;
import com.project.shahil.dto.customer.Item;
import com.project.shahil.dto.merchant.Product;
import com.project.shahil.dto.merchant.Registration;
import com.project.shahil.helper.merchant.HibernateUtil;

@SpringBootApplication
public class ShahilApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShahilApplication.class, args);
		System.out.println("Application Started......");

//		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
//		Session session = sessionFactory.openSession();
//		session.beginTransaction();
//		
//		Registration r = new Registration();
//		r.setFname("mohamed");
//		r.setLname("baig");
//		r.setEmail("mohamedbaig@gmail.com");
//		r.setAddress("vadagarai");
//		r.setCity("periyakulam");
//		r.setGender("male");
//		r.setMobile("9600221162");
//		r.setPassword("12345@Baig");
//		r.setUsername("baig_123");
//		
//		Product p1 = new Product();
//		p1.setBrand("surfexcel");
//		p1.setCategory("washing");
//		p1.setPrice(140.00);
//		p1.setStock(200);
//		
//		Product p2 = new Product();
//		p2.setBrand("ariel");
//		p2.setCategory("washing");
//		p2.setPrice(150.00);
//		p2.setStock(100);
//		
//		Product p3 = new Product();
//		p3.setBrand("tide");
//		p3.setCategory("washing");
//		p3.setPrice(110.00);
//		p3.setStock(50);
//		
//		List<Product> list = new ArrayList<>();
//		list.add(p1);
//		list.add(p2);
//		list.add(p3);
//		r.setProducts(list);
//		
//		Registration r1 = new Registration();
//		r1.setFname("mohamed");
//		r1.setLname("ashik");
//		r1.setEmail("ashik@gmail.com");
//		r1.setAddress("vadagarai");
//		r1.setCity("periyakulam");
//		r1.setGender("male");
//		r1.setMobile("9042155451");
//		r1.setPassword("12345@Ashik");
//		r1.setUsername("ashik_123");
//		
//		Product ap1 = new Product();
//		ap1.setBrand("dettol");
//		ap1.setCategory("soap");
//		ap1.setPrice(40.00);
//		ap1.setStock(250);
//		
//		Product ap2 = new Product();
//		ap2.setBrand("cinthol");
//		ap2.setCategory("soap");
//		ap2.setPrice(45.00);
//		ap2.setStock(120);
//		
//		Product ap3 = new Product();
//		ap3.setBrand("lifebuoy");
//		ap3.setCategory("soap");
//		ap3.setPrice(350.00);
//		ap3.setStock(200);
//		
//		List<Product> list1 = new ArrayList<>();
//		list1.add(ap1);
//		list1.add(ap2);
//		list1.add(ap3);
//		r1.setProducts(list1);
//		
//		Registration r2 = new Registration();
//		r2.setFname("mohamed");
//		r2.setLname("shahil");
//		r2.setEmail("shahil.m.mohamed@gmail.com");
//		r2.setAddress("vadagarai");
//		r2.setCity("periyakulam");
//		r2.setGender("male");
//		r2.setMobile("8608841424");
//		r2.setPassword("12345@Shahil");
//		r2.setUsername("shahil_123");
//		
//		Product sp1 = new Product();
//		sp1.setBrand("samsung");
//		sp1.setCategory("mobile");
//		sp1.setPrice(35550.00);
//		sp1.setStock(20);
//		
//		Product sp2 = new Product();
//		sp2.setBrand("apple");
//		sp2.setCategory("mobile");
//		sp2.setPrice(55550.00);
//		sp2.setStock(10);
//		
//		Product sp3 = new Product();
//		sp3.setBrand("xiaomi");
//		sp3.setCategory("mobile");
//		sp3.setPrice(25550.00);
//		sp3.setStock(50);
//		
//		List<Product> list2 = new ArrayList<>();
//		list2.add(sp1);
//		list2.add(sp2);
//		list2.add(sp3);
//		r2.setProducts(list2);
//		
//		session.save(r);
//		session.save(p1);
//		session.save(p2);
//		session.save(p3);
//		
//		session.save(r1);
//		session.save(ap1);
//		session.save(ap2);
//		session.save(ap3);
//		
//		session.save(r2);
//		session.save(sp1);
//		session.save(sp2);
//		session.save(sp3);
//		
//		Customer c = new Customer();
//		c.setFname("mohamed");
//		c.setLname("shahil");
//		c.setUsername("_sh.ah.il_");
//		c.setEmail("mohamedshahilm2000@gmail.com");
//		c.setPassword("12345@Shahil");
//		c.setGender("male");
//		c.setMobile("8608841424");
//		c.setAddress("vadagarai");
//		c.setCity("periyakulam");
//		
//		session.save(c);
//		session.getTransaction().commit();
//		session.close();

	}

}