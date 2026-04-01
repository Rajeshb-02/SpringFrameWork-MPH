//package com.mphasis.springjdbcapp.dao;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//import org.springframework.jdbc.core.BeanPropertyRowMapper;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Repository;
//
//import com.mphasis.springjdbcapp.SpringConfig;
//import com.mphasis.springjdbcapp.model.Contact;
//@Repository
//public class ContactDAO {
//	@Autowired
//	private JdbcTemplate jdbcTemplate;
//	public List<Contact> findAll(){
//		
//		String query = "select * from Contact";
//		return jdbcTemplate.query(query, new BeanPropertyRowMapper<Contact>(Contact.class));
//	
//		
//	}
//	
//	public Contact findById(String id) {
//		
//		String query="select * from Contact where id =?";
//		 return jdbcTemplate.queryForObject(query,new BeanPropertyRowMapper<Contact>(Contact.class),id);
//		
//		
//	}
//		public int save(Contact contact) {
//			
//			String query="insert into Contact(id,name,email) values(?,?,?)";
//			
//			
//			int n = jdbcTemplate.update(query,contact.getId(),contact.getName(),contact.getEmail());
//			return n;
//			
//			
//			
//		}
//		public int delete(String id) {
//			
//			
//			String query="delete from Contact where id=?";
//			
//			
//			
//			
//			int n = jdbcTemplate.update(query,id);
//			return n;
//			
//		}
//		public  int  updateEmail(String id, String newemail) {
//			AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
//
//			JdbcTemplate jdbcTemplate = container.getBean("jdbcTemplate",JdbcTemplate.class);
//			String query="update Contact set email=? where id=?";
//			
//			
//			
//			
//			int n = jdbcTemplate.update(query, newemail,id);
//			return n;
//			
//			
//		}
//		
//	}
//
//
//
//
