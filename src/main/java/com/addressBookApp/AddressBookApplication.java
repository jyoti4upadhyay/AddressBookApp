package com.addressBookApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication  
//(@Configuration+@EnableAutoConfiguration+@ComponentScan)

public class AddressBookApplication{
	public static void main(String[] args) {
		SpringApplication.run(AddressBookApplication.class,args);
	}
}