package com.project.shahil.helper;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.project.shahil.dto.merchant.Registration;


public class ConfigClass {
	
	public static SessionFactory getSession()
	{
		System.out.println("In configclass");
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Registration.class);
		SessionFactory sf = cfg.buildSessionFactory();
		return sf;
	}

}
