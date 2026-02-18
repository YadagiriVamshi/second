package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.Student2repo;
import com.example.demo.entity.Student2;
@Service
public class StudentService {
	@Autowired
	private Student2repo re;
	public String deletemethod(int id) {
		re.deleteById(id);
		return "done";
	}
	
}
