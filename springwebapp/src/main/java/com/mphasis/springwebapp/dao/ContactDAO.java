package com.mphasis.springwebapp.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mphasis.springwebapp.config.*;
import com.mphasis.springwebapp.model.Contact;
@Repository("contactDAO")
public class ContactDAO {
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public List<Contact> findAll(){
		
//			AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
//			JdbcTemplate jdbcTemplate = container.getBean("jdbcTemplate",JdbcTemplate.class);
		
	
		
		String query="select * from Contact ";
		 return jdbcTemplate.query(query,new BeanPropertyRowMapper<Contact>(Contact.class));
		
		
	}
	
}