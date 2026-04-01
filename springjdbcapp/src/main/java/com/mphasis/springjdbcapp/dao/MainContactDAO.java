//package com.mphasis.springjdbcapp.dao;
//
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//
//import com.mphasis.springjdbcapp.SpringConfig;
//import com.mphasis.springjdbcapp.model.Contact;
//import com.mphasis.springjdbcapp.dao.ContactDAO;
//
//public class MainContactDAO {
//	
//	public static void main(String[] args) {
//		
//	//save();
//		findAll();	
//	}
//
//	private static void save() {
//		AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
//		
//		ContactDAO contactDAO = container.getBean("contactDAO",ContactDAO.class);
//		
//		int n = contactDAO.save(new Contact("C3","Jain","jain@msn.com"));
//		System.out.println(n + "records(s) saved...");
//	}
//	
//
//public static void findAll() {
//	
//
//AnnotationConfigApplicationContext container = new AnnotationConfigApplicationContext(SpringConfig.class);
//	 
//	ContactDAO ContactDAO = container.getBean("contactDAO",ContactDAO.class);
//	
//	ContactDAO.findAll().stream().forEach(c -> System.out.println(c.getName()+ ","+c.getEmail()));
//	
//	container.close();
//	}
//
//}
