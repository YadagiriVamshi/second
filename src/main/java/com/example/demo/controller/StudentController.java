package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student2;
import com.example.demo.service.StudentService;
@RestController
public class StudentController {
	@Autowired
	private StudentService ser;
	@DeleteMapping("{id}")
	public String delete(@PathVariable int id) { 
		return ser.deletemethod(id);
	}
	}
