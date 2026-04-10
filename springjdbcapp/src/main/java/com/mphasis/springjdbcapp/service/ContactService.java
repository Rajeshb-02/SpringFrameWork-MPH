package com.mphasis.springjdbcapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.mphasis.springjdbcapp.dao.ContactDAO;
import com.mphasis.springjdbcapp.model.Contact;
@Service("contactService")

public class ContactService {
	@Autowired
	private ContactDAO contactDAO;
	@Transactional(propagation = Propagation.REQUIRED)
	public int createContactDAO(Contact contact) {
		return contactDAO.save(contact);
	}
	public List<Contact> getAllContacts() {
		// TODO Auto-generated method stub
		return null;
	}
	

}
