package com.addressBookApp.service;
import java.util.*;

import org.springframework.stereotype.Service;
import com.addressBookApp.model.Contact;

@Service 

public class AddressBookService{
	private List<Contact> contactLs=new ArrayList<>();
	
	public Contact addContact(Contact cont) {
		contactLs.add(cont);
		return cont;
	}
	public List<Contact> getAllContact(){
		return contactLs;
	}
	
}