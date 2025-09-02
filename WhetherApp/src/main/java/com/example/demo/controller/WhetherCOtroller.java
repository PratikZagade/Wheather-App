package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Whether;
import com.example.demo.service.WHetherService;

@RestController
public class WhetherCOtroller {

	@Autowired
	WHetherService service;

	@PostMapping("whether")
	String addWHetherDtails(@RequestBody Whether w) {
		service.saveWhetherDetails(w);
		return "whether added";
	}

	@GetMapping("whether/{id}")
	Whether getWhether(@PathVariable int id) {

		return service.getWhetherDetails(id);
		
	}

}
