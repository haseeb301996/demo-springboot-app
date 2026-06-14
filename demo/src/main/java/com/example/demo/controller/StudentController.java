package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@GetMapping("/save")
	public String createStudent() {
//		req.setAge(req.getAge());
//		req.setName(req.getName());
		
		//return ResponseEntity.status(200).body("api created.....");
		return "api created";
	}
	

}
