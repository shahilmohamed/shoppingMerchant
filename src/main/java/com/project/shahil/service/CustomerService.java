package com.project.shahil.service;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.shahil.dao.CustomerDao;
import com.project.shahil.dto.customer.Customer;

@Service
public class CustomerService {
	
	@Autowired
	CustomerDao customerDao;

	public HashMap<String, Object> login(Customer c) {
		HashMap<String, Object> list = new HashMap<>();
		Customer result = customerDao.login(c);
		if(result!=null)
		{
			list.put("msg","login successfull");
			result.setPassword("*************");
			list.put("Object", result);
		}
		else
		{
			list.put("msg", "Login failed");
		}
		return list;
	}

	public String signUp(Customer c) {
		return customerDao.signUp(c);
	}

}
