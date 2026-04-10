package com.mphasis.springwebapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mphasis.springwebapp.model.Contact;
import com.mphasis.springwebapp.service.ContactService;


@RestController
@RequestMapping("/api/v1/contacts")
public class ContactsRestController {
	
	@Autowired
	private ContactService contactService;
	
	
	@GetMapping
	public ResponseEntity<List<Contact>> getAllContacts(){
		return ResponseEntity.ok(contactService.getAllContacts());
	}

}
