package com.mphasis.springjdbcapp;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import com.mphasis.springjdbcapp.model.Contact;

public class MainApp {
	
	public static void main(String[] args) {
	
		//findAll();
		//save();
		//findById("C3");
		//delete("C3");
		updateEmail("C004", "Allen.prince@example.com");
		

		
	}

	private static void findAll() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		
		JdbcTemplate jdbcTemplate = container.getBean("jdbcTemplate",JdbcTemplate.class);
		String query="select * from Contact";
		
		
		List<Contact> contacts = jdbcTemplate.query(query, new BeanPropertyRowMapper<Contact>(Contact.class));
		
		for(Contact c : contacts){
			System.out.println(c.getId() + "," + c.getName() + "," + c.getEmail());
		}
		container.close();
	}
	
	private static void save() {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		
		JdbcTemplate jdbcTemplate = container.getBean("jdbcTemplate",JdbcTemplate.class);
		String query="insert into Contact(id,name,email) values(?,?,?)";
		Object[] params = {"C3","Ken","ken@gmail.com"};
		
		
		
		int n = jdbcTemplate.update(query,params);
		System.out.println(n + "records(s) inserted...");
	
		container.close();
	}
	private static void findById(String id) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		
		JdbcTemplate jdbcTemplate = container.getBean("jdbcTemplate",JdbcTemplate.class);
		String query="select * from Contact where id =?";
		Object[] params = {id};
		Contact c = jdbcTemplate.queryForObject(query,new BeanPropertyRowMapper<Contact>(Contact.class),id);
		
		
		System.out.println(c.getId() +"," + c.getName() + "," + c.getEmail());
	
		container.close();
	}
	
	private static void delete(String id) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		
		JdbcTemplate jdbcTemplate = container.getBean("jdbcTemplate",JdbcTemplate.class);
		String query="delete from Contact where id=?";
		
		
		
		
		int n = jdbcTemplate.update(query,id);
		System.out.println(n + "records(s) deleted...");
	
		container.close();
	}
	
	private static void updateEmail(String id, String newemail) {
		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
		
		JdbcTemplate jdbcTemplate = container.getBean("jdbcTemplate",JdbcTemplate.class);
		String query="update Contact set email=? where id=?";
		
		
		
		
		int n = jdbcTemplate.update(query, newemail,id);
		System.out.println(n + "records(s) update...");
	
		container.close();
	}
	
	
	

}
