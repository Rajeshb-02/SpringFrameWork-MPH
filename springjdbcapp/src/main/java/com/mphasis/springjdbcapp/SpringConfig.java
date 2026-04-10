//package com.mphasis.springjdbcapp;
//
//import javax.sql.DataSource;
//
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.EnableAspectJAutoProxy;
//import org.springframework.context.annotation.Scope;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.jdbc.datasource.DataSourceTransactionManager;
//import org.springframework.jdbc.datasource.DriverManagerDataSource;
//import org.springframework.transaction.PlatformTransactionManager;
//import org.springframework.transaction.annotation.EnableTransactionManagement;
//@EnableAspectJAutoProxy
//@EnableTransactionManagement
//@Configuration
//@ComponentScan(basePackages = {"com.mphasis.springjdbcapp"})
//public class SpringConfig {
//	
//	@Bean(name = "dataSource")
//	public DriverManagerDataSource driverManagerDataSource() {
//	    DriverManagerDataSource ds = new DriverManagerDataSource();
//	    ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
//	    ds.setUrl("jdbc:mysql://localhost:3306/springdb");
//	    ds.setUsername("root");
//	    ds.setPassword("root@39");
//	    return ds;
//	}
//
//	@Bean(name = "jdbcTemplate")
//	public JdbcTemplate jdbcTemplate(DriverManagerDataSource ds) {
//	    return new JdbcTemplate(ds);
//	}
//	
//	@Bean(name = "dataSource")
//	public DataSource dataSource() {
//	    DriverManagerDataSource ds = new DriverManagerDataSource();
//	    ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
//	    ds.setUrl("jdbc:mysql://localhost:3306/springdb");
//	    ds.setUsername("root");
//	    ds.setPassword("root@39");
//	    return ds;
//	}
//
//	@Bean(name = "jdbcTemplate")
//	public JdbcTemplate jdbcTemplate(@Qualifier("dataSource") DataSource ds) {
//	    return new JdbcTemplate(ds);
//	}
//	@Bean
//	public PlatformTransactionManager transactionManager(DataSource datasource) {
//		return new DataSourceTransactionManager();
//	}
//
//	
//}
