package com.project.shahil.dao;

import java.util.HashMap;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.project.shahil.dto.customer.Customer;
import com.project.shahil.helper.ConfigClass;
import com.project.shahil.helper.merchant.HibernateUtil;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Repository
public class CustomerDao {
	
	public String signUp(Customer c)
	{
		Customer customer = new Customer();
		customer.setFname(c.getFname());
		customer.setLname(c.getLname());
		customer.setEmail(c.getEmail());
		customer.setPassword(c.getPassword());
		customer.setUsername(c.getUsername());
		customer.setGender(c.getGender());
		customer.setAddress(c.getAddress());
		customer.setCity(c.getCity());
		customer.setMobile(c.getMobile());
		Session session = HibernateUtil.getSessionFactory().getCurrentSession();
		Transaction tr = session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Customer> query = builder.createQuery(Customer.class);
		Root<Customer> root = query.from(Customer.class);
		Predicate condition = builder.equal(root.get("email"), c.getEmail());
		query.select(root).where(condition);
		Customer result = session.createQuery(query).getSingleResultOrNull();
		if(result!=null)
		{
			session.close();
			return "User present";
		}
		else {
			session.save(customer);
			tr.commit();
			session.close();
		}
		
		return "Account created";
	}

	public Customer login(Customer c) {
		SessionFactory factory = ConfigClass.getSession();
		Session session = factory.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Customer> query = builder.createQuery(Customer.class);
		Root<Customer> root = query.from(Customer.class);
		Predicate condition = builder.equal(root.get("email"), c.getEmail());
		Predicate condition2 = builder.equal(root.get("password"), c.getPassword());
		query.select(root).where(builder.and(condition,condition2));
		Customer result = session.createQuery(query).getSingleResultOrNull();
		return result;
	}

}
