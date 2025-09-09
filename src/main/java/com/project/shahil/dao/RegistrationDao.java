package com.project.shahil.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.springframework.stereotype.Repository;

import com.project.shahil.dto.merchant.Product;
import com.project.shahil.dto.merchant.Registration;
//import com.project.shahil.dto.merchant.Registration_product;
import com.project.shahil.helper.ConfigClass;
import com.project.shahil.helper.merchant.HibernateUtil;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Repository
public class RegistrationDao {
	
	public List<Registration> view()
	{
		SessionFactory factory = ConfigClass.getSession();
		Session session = factory.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Registration> query = builder.createQuery(Registration.class);
		Root<Registration> root = query.from(Registration.class);
		query.select(root).from(Registration.class);
		List<Registration> result = session.createQuery(query).getResultList();
		session.close();
		return result;
	}
	
	public String signup(Registration reg) {
		// TODO Auto-generated method stub
		Registration r = new Registration();
		r.setUserid(reg.getUserid());
		r.setFname(reg.getFname());
		r.setLname(reg.getLname());
		r.setEmail(reg.getEmail());
		r.setUsername(reg.getUsername());
		r.setPassword(reg.getPassword());
		r.setMobile(reg.getMobile());
		r.setGender(reg.getGender());
		r.setAddress(reg.getAddress());
		r.setCity(reg.getCity());
		SessionFactory factory = ConfigClass.getSession();
		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Registration> query = builder.createQuery(Registration.class);
		Root<Registration> root = query.from(Registration.class);
		Predicate condition = builder.equal(root.get("email"), reg.getEmail());
		query.select(root).where(condition);
		Registration result = session.createQuery(query).getSingleResultOrNull();
		if(result==null)
		{
			session.save(r);
			tr.commit();
		}
		else
		{
			session.close();
			return "User present";
		}
		session.close();
		return "Account created";
	}
	
	public Registration login(Registration reg)
	{
		SessionFactory factory = ConfigClass.getSession();
		Session session = factory.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Registration> query = builder.createQuery(Registration.class);
		Root<Registration> root = query.from(Registration.class);
		Predicate condition = builder.equal(root.get("email"), reg.getEmail());
		Predicate condition2 = builder.equal(root.get("password"), reg.getPassword());
		query.select(root).where(builder.and(condition, condition2));
		Registration result = session.createQuery(query).getSingleResultOrNull();
		session.close();
		return result;
	}

	public List<Object[]> getProductById(Integer id) {
		// TODO Auto-generated method stub
		Integer registration_userid=id;
		Session session = HibernateUtil.getSessionFactory().openSession();
		session.beginTransaction();
		String sql = "SELECT p1_1.id, p1_1.brand, p1_1.category, p1_1.price, p1_1.stock "
                + "FROM registration_Product p1_0 "
                + "JOIN Product p1_1 ON p1_1.id = p1_0.products_id "
                + "WHERE p1_0.Registration_userid = :registrationUserid";
		NativeQuery<Object[]> query = session.createNativeQuery(sql);
		query.setParameter("registrationUserid", registration_userid);
		List<Object[]> result = query.getResultList();
		session.close();
		
		return result;
	}

	public Product getProduct(Integer myid) {
		SessionFactory factory = ConfigClass.getSession();
		Session session = factory.openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Product> query = builder.createQuery(Product.class);
		Root<Product> root = query.from(Product.class);
		Predicate condition = builder.equal(root.get("id"), myid);
		query.select(root).where(condition);
		Product result = session.createQuery(query).getSingleResultOrNull();
		session.close();
		return result;
	}

	public String add(Product pro, String id) {
		SessionFactory sessionFactory = ConfigClass.getSession();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		try
		{
			Registration merchant = session.get(Registration.class, id);
			if (merchant == null) {
                System.out.println("Merchant not found!");
                session.close();
                return "Failure";
            }
			Product product = new Product();
			product.setBrand(pro.getBrand());
			product.setCategory(pro.getCategory());
			product.setPrice(pro.getPrice());
			product.setStock(pro.getStock());
			List<Product> existingproduct = merchant.getProducts();
			existingproduct.add(product);
			session.persist(product);
			transaction.commit();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		session.close();
		return "Success";
	}

	public String updateProduct(Product pro) {
		int id = pro.getId();
		SessionFactory factory = ConfigClass.getSession();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		session.saveOrUpdate(pro);
		transaction.commit();
		session.close();
		return "Product "+id+" updated Success";
	}

	public String deleteProduct(Integer myid) {
		SessionFactory factory = ConfigClass.getSession();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		String query = "delete from registration_product where products_id=:productid";
		session.createNativeQuery(query).setParameter("productid", myid).executeUpdate();
		Product product = session.get(Product.class, myid);
		if(product!=null)
		{
			session.remove(product);
		}
		else
		{
			session.close();
			return "No product found";
		}
		transaction.commit();
		session.close();
		return "Deleted";
	}
	
	public List<Product> getAllProducts()
	{
		Session session = HibernateUtil.getSessionFactory().openSession();
		CriteriaBuilder builder = session.getCriteriaBuilder();
		CriteriaQuery<Product> query = builder.createQuery(Product.class);
		Root<Product> root = query.from(Product.class);
		query.select(root).from(Product.class);
		List<Product> list = session.createQuery(query).getResultList();
		session.close();
		return list;
	}

}
