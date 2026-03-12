
package com.addressBookApp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.addressBookApp.service.AddressBookService;
import com.addressBookApp.model.Contact;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController{
	@Autowired 
	AddressBookService service;
	
	@PostMapping("/add")
	public Contact addContact(@RequestBody Contact contact) {
		return service.addContact(contact);
		}
	@GetMapping("/all")
	public List<Contact>getAllContact(){
		return service.getAllContact();
	}
}
