package com.Hotel.apis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Hotel.apis.entity.Customre;
import com.Hotel.apis.repository.CustomreRepository;

@RestController
public class Controller {
	
	@Autowired
	CustomreRepository repo;
	@GetMapping("/customre")
	public List<Customre> grtAllcustomre() {
		 List<Customre>obj=repo.findAll();
		 return obj;
	}
	@GetMapping("customre/{id}")
	public Customre getcustomre(@PathVariable int id) {
		Customre cust=repo.findById(id).get();
		return cust;
	}
	
	@PostMapping("customre/add")
		public void createcustomre(@RequestBody Customre customre) {
			repo.save(customre);
		}
	@DeleteMapping("/customre/delete/{id}")
	public void removecustomre(@PathVariable int id) {
		Customre cus=repo.findById(id).get();
		repo.delete(cus);
		
	}

}
