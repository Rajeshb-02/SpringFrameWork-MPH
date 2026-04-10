package com.mphasis.springwebapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.mphasis.springwebapp.dao.ContactDAO;
import com.mphasis.springwebapp.model.Contact;
@Service("contactService")
@Transactional(propagation = Propagation.REQUIRED)
public class ContactService {
	@Autowired
	private ContactDAO contactDAO;

	public List<Contact> getAllContacts(){
		return contactDAO.findAll();
	}

	public void createContact(Contact contact) {
		// TODO Auto-generated method stub
		
	}

}
