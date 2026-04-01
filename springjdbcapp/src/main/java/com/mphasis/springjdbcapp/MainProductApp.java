package com.mphasis.springjdbcapp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mphasis.springjdbcapp.model.Product;
import com.mphasis.springjdbcapp.repository.ProductRepository;

public class MainProductApp {
    public static void main(String[] args) {
       
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);

        
        ProductRepository repo = context.getBean(ProductRepository.class);

       
        repo.save(new Product("Laptop", 999.99, 10));
        repo.save(new Product("Mouse", 25.50, 50));

        
        System.out.println("Find by ID (1): " + repo.findById(1));

       
        System.out.println("\nAll Products:");
        repo.findAll().forEach(System.out::println);

        
        repo.update(new Product(1, "Laptop", 899.99, 10));
        System.out.println("\nAfter Update:");
        System.out.println(repo.findById(1));

       
        System.out.println("\nFind by name 'Mo':");
        repo.findByName("Mo").forEach(System.out::println);

       
        repo.deleteById(2);
        System.out.println("\nAfter Deletion:");
        repo.findAll().forEach(System.out::println);

        
        context.close();
    }
}
