package com.project.shahil.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.shahil.dao.RegistrationDao;
import com.project.shahil.dto.merchant.Product;
import com.project.shahil.dto.merchant.Registration;

@Service
public class RegistrationService {
	
	@Autowired
	RegistrationDao registrationDao;
	
	public HashMap<String, Object> login(Registration reg)
	{
		Registration list = registrationDao.login(reg);
		HashMap<String, Object> hm = new HashMap<>();
		if(list!=null) {
			hm.put("msg", "Login successfully");
			list.setPassword("*********");
			hm.put("object", list);
		}
		else
			hm.put("msg", "Login failed");
		return hm;
	}

	public HashMap<String, String> signup(Registration reg) {
		// TODO Auto-generated method stub
		String str = registrationDao.signup(reg);
		HashMap<String, String> hm = new HashMap<>();
		if(str.equals("Account created"))
		{
			hm.put("msg", "Account created");
		}
		else
		{
			hm.put("msg", str);
		}
		return hm;
	}

	public List<HashMap<String, Object>> getProductById(Integer id) {
		List<Object[]> list = registrationDao.getProductById(id);
		List<HashMap<String, Object>> al = new ArrayList<>();
		for(int i=0;i<list.size();i++)
		{
			HashMap<String, Object> hm = new HashMap<>();
			Object[] arr= list.get(i);
			for(int j=0;j<arr.length;j++)
			{
				if(j==0)
					hm.put("id", arr[j]);
				if(j==1)
					hm.put("brand", arr[j]);
				if(j==2)
					hm.put("category", arr[j]);
				if(j==3)
					hm.put("price", arr[j]);
				if(j==4)
					hm.put("stock", arr[j]);
			}
			al.add(hm);
		}
		return al;
	}

	public Product getProduct(Integer myid) {
		Product list = registrationDao.getProduct(myid);
		return list;
	}

	public String add(Product pro, String id) {
		String s = registrationDao.add(pro,id);
		return s;
	}
	
	public String updateProduct(Product pro)
	{
		String msg = registrationDao.updateProduct(pro);
		return msg;
	}

	public String deleteProduct(Integer myid) {
		String msg = registrationDao.deleteProduct(myid);
		return msg;
	}
	public List<Registration> view()
	{
		List<Registration> list = registrationDao.view();
		return list;
	}
	public List<Product> getAllProducts()
	{
		List<Product> list = registrationDao.getAllProducts();
		return list;
	}

	

}
