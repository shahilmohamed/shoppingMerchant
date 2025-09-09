package com.project.shahil.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.project.shahil.dto.merchant.Product;
import com.project.shahil.dto.merchant.Registration;
import com.project.shahil.service.RegistrationService;

@RestController
@CrossOrigin(origins = "http://localhost:4201", methods = {RequestMethod.POST, RequestMethod.GET, RequestMethod.PUT, RequestMethod.DELETE})
public class RegistrationController {
	
	@Autowired
	RegistrationService registrationService; 
	
	@PostMapping("signup")
	public HashMap<String, String> signup(@RequestBody Registration reg)
	{
		HashMap<String, String> hm = registrationService.signup(reg);
		return hm; 
	}
	
	@PostMapping("login")
	public HashMap<String, Object> login(@RequestBody Registration reg)
	{
		HashMap<String, Object> list = registrationService.login(reg);
		return list;
	}
	
	@PostMapping("addProduct/{id}")
	public String add(@RequestBody Product pro, @PathVariable String id)
	{
		String str = registrationService.add(pro,id);
		return str;
	}
	
	@GetMapping("getproductsByMerchantId/{id}")
	public List<HashMap<String, Object>> getProductById(@PathVariable String id)
	{
		Integer myid = Integer.parseInt(id);
		List<HashMap<String, Object>> list = registrationService.getProductById(myid);
		return list;
	}
	
	@GetMapping("getproductById/{id}")
	public Product getProduct(@PathVariable String id)
	{
		Integer myid = Integer.parseInt(id);
		Product list = registrationService.getProduct(myid);
		return list;
	}
	
	@PutMapping("/updateProduct")
	public String updateProduct(@RequestBody Product pro)
	{
		String msg = registrationService.updateProduct(pro);
		return msg;
	}
	
	@DeleteMapping("deleteProduct/{id}")
	public String deleteProduct(@PathVariable String id)
	{
		Integer myid = Integer.parseInt(id);
		String msg = registrationService.deleteProduct(myid);
		return msg;
	}
	
	@GetMapping("getAllProductsAndMerchant")
	public List<Registration> view()
	{
		List<Registration> list = registrationService.view();
		return list;
	}
	
}
