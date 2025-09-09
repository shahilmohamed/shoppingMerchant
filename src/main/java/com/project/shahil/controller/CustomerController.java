package com.project.shahil.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.project.shahil.dao.CustomerDao;
import com.project.shahil.dto.customer.Customer;
import com.project.shahil.dto.merchant.Product;
import com.project.shahil.service.CustomerService;
import com.project.shahil.service.RegistrationService;

@RestController
@CrossOrigin(origins = "http://localhost:4200", methods = {RequestMethod.POST, RequestMethod.GET, RequestMethod.PUT, RequestMethod.DELETE})
public class CustomerController {
	
	@Autowired
	RegistrationService registrationService;
	
	@Autowired
	CustomerDao customerDao;
	
	@Autowired
	CustomerService customerService;
	
	@GetMapping("getAllProducts")
	public List<Product> getAllProducts()
	{
		List<Product> list = registrationService.getAllProducts();
		return list;
	}
	@PostMapping("customerSignup")
	public String signUp(@RequestBody Customer c) {
		return customerService.signUp(c);
	}
	@PostMapping("customerLogin")
	public HashMap<String, Object> customerLogin(@RequestBody Customer c)
	{
		HashMap<String, Object> list = customerService.login(c);
		return list;
	}
}
